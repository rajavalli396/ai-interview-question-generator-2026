import { useEffect, useState } from 'react'
import toast from 'react-hot-toast'
import { Trash2, Lightbulb, Inbox } from 'lucide-react'
import AppLayout from '../components/AppLayout'
import QuestionCard from '../components/QuestionCard'
import { getHistory, deleteHistory } from '../api/historyApi'

export default function History() {
  const [history, setHistory] = useState([])
  const [loading, setLoading] = useState(true)
  const [expandedId, setExpandedId] = useState(null)

  const loadHistory = async () => {
    setLoading(true)
    try {
      const { data } = await getHistory()
      setHistory(data)
    } catch (err) {
      toast.error('Failed to load history')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    loadHistory()
  }, [])

  const handleDelete = async (id) => {
    try {
      await deleteHistory(id)
      setHistory((prev) => prev.filter((h) => h.id !== id))
      toast.success('Deleted from history')
    } catch {
      toast.error('Failed to delete this record')
    }
  }

  return (
    <AppLayout>
      <h1 className="text-2xl font-bold mb-1">Your Interview History</h1>
      <p className="text-gray-500 dark:text-gray-400 mb-6">
        Revisit previously generated question sets, or remove ones you no longer need.
      </p>

      {loading ? (
        <div className="flex justify-center py-16">
          <div className="h-8 w-8 border-4 border-brand-500 border-t-transparent rounded-full animate-spin" />
        </div>
      ) : history.length === 0 ? (
        <div className="flex flex-col items-center justify-center py-20 text-gray-400">
          <Inbox size={40} className="mb-3" />
          <p>No history yet. Generate your first question set!</p>
        </div>
      ) : (
        <div className="space-y-4">
          {history.map((item) => (
            <div
              key={item.id}
              className="bg-white dark:bg-gray-900 border border-gray-100 dark:border-gray-800 rounded-xl shadow-sm p-5"
            >
              <div className="flex items-start justify-between">
                <div>
                  <h3 className="font-semibold text-lg">{item.technology}</h3>
                  <p className="text-sm text-gray-500 dark:text-gray-400">
                    {item.difficulty} · {item.experience} · {item.createdDate}
                  </p>
                </div>
                <div className="flex items-center gap-3">
                  <button
                    onClick={() => setExpandedId(expandedId === item.id ? null : item.id)}
                    className="text-sm text-brand-600 dark:text-brand-400 hover:underline"
                  >
                    {expandedId === item.id ? 'Hide' : 'View'}
                  </button>
                  <button
                    onClick={() => handleDelete(item.id)}
                    className="p-2 rounded-lg text-red-500 hover:bg-red-50 dark:hover:bg-red-950 transition"
                    aria-label="Delete"
                  >
                    <Trash2 size={16} />
                  </button>
                </div>
              </div>

              {expandedId === item.id && (
                <div className="mt-4 space-y-3">
                  {item.qaList.map((qa, idx) => (
                    <QuestionCard key={idx} index={idx} question={qa.question} answer={qa.answer} />
                  ))}

                  {item.tips?.length > 0 && (
                    <div className="bg-brand-50 dark:bg-gray-800 border border-brand-100 dark:border-gray-700 rounded-xl p-4 mt-3">
                      <h4 className="flex items-center gap-2 font-medium text-brand-700 dark:text-brand-400 mb-2 text-sm">
                        <Lightbulb size={16} /> Tips
                      </h4>
                      <ul className="list-disc list-inside space-y-1 text-sm text-gray-700 dark:text-gray-300">
                        {item.tips.map((tip, idx) => (
                          <li key={idx}>{tip}</li>
                        ))}
                      </ul>
                    </div>
                  )}
                </div>
              )}
            </div>
          ))}
        </div>
      )}
    </AppLayout>
  )
}
