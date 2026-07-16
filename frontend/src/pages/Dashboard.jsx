import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { Wand2, History, TrendingUp } from 'lucide-react'
import AppLayout from '../components/AppLayout'
import { useAuth } from '../context/AuthContext'
import { getHistory } from '../api/historyApi'

export default function Dashboard() {
  const { user } = useAuth()
  const [stats, setStats] = useState({ total: 0, technologies: 0 })
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    const loadStats = async () => {
      try {
        const { data } = await getHistory()
        const uniqueTech = new Set(data.map((h) => h.technology))
        setStats({ total: data.length, technologies: uniqueTech.size })
      } catch {
        // Silently ignore; dashboard stats are non-critical
      } finally {
        setLoading(false)
      }
    }
    loadStats()
  }, [])

  return (
    <AppLayout>
      <h1 className="text-2xl font-bold mb-1">Welcome back, {user?.name?.split(' ')[0]} 👋</h1>
      <p className="text-gray-500 dark:text-gray-400 mb-8">
        Generate AI-powered interview questions tailored to your target role.
      </p>

      <div className="grid grid-cols-1 sm:grid-cols-3 gap-4 mb-10">
        <div className="bg-white dark:bg-gray-900 rounded-xl p-5 border border-gray-100 dark:border-gray-800 shadow-sm">
          <p className="text-sm text-gray-500 dark:text-gray-400">Question Sets Generated</p>
          <p className="text-3xl font-bold mt-1 text-brand-600 dark:text-brand-400">
            {loading ? '—' : stats.total}
          </p>
        </div>
        <div className="bg-white dark:bg-gray-900 rounded-xl p-5 border border-gray-100 dark:border-gray-800 shadow-sm">
          <p className="text-sm text-gray-500 dark:text-gray-400">Technologies Practiced</p>
          <p className="text-3xl font-bold mt-1 text-brand-600 dark:text-brand-400">
            {loading ? '—' : stats.technologies}
          </p>
        </div>
        <div className="bg-white dark:bg-gray-900 rounded-xl p-5 border border-gray-100 dark:border-gray-800 shadow-sm">
          <p className="text-sm text-gray-500 dark:text-gray-400">Status</p>
          <p className="text-3xl font-bold mt-1 flex items-center gap-1 text-green-600">
            <TrendingUp size={22} /> Active
          </p>
        </div>
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
        <Link
          to="/generate"
          className="group flex items-center gap-4 p-6 rounded-xl bg-brand-600 hover:bg-brand-700 text-white shadow-md transition"
        >
          <Wand2 size={28} />
          <div>
            <p className="font-semibold text-lg">Generate Questions</p>
            <p className="text-brand-100 text-sm">Create a new AI-powered question set</p>
          </div>
        </Link>

        <Link
          to="/history"
          className="group flex items-center gap-4 p-6 rounded-xl bg-white dark:bg-gray-900 border border-gray-200 dark:border-gray-800 hover:shadow-md transition"
        >
          <History size={28} className="text-brand-600 dark:text-brand-400" />
          <div>
            <p className="font-semibold text-lg">View History</p>
            <p className="text-gray-500 dark:text-gray-400 text-sm">Review your saved question sets</p>
          </div>
        </Link>
      </div>
    </AppLayout>
  )
}
