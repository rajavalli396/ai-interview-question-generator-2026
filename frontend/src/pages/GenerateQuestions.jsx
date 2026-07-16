import { useState } from 'react'
import toast from 'react-hot-toast'
import { Wand2, Loader2, Lightbulb } from 'lucide-react'
import AppLayout from '../components/AppLayout'
import QuestionCard from '../components/QuestionCard'
import { generateQuestions } from '../api/aiApi'

const DIFFICULTIES = ['Beginner', 'Intermediate', 'Advanced']
const EXPERIENCE_LEVELS = ['0-1 years', '1-3 years', '3-5 years', '5+ years']

export default function GenerateQuestions() {
  const [form, setForm] = useState({ technology: '', difficulty: 'Beginner', experience: '0-1 years', count: 10 })
  const [loading, setLoading] = useState(false)
  const [result, setResult] = useState(null)

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value })

  const handleSubmit = async (e) => {
    e.preventDefault()
    if (!form.technology.trim()) {
      toast.error('Please enter a technology (e.g. React, Java, SQL)')
      return
    }
    setLoading(true)
    setResult(null)
    try {
      const { data } = await generateQuestions({ ...form, count: Number(form.count) })
      setResult(data)
      toast.success('Questions generated and saved to your history!')
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to generate questions. Please try again.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <AppLayout>
      <h1 className="text-2xl font-bold mb-1">Generate Interview Questions</h1>
      <p className="text-gray-500 dark:text-gray-400 mb-6">
        Tell us what you're preparing for and let Gemini AI build a custom question set.
      </p>

      <form
        onSubmit={handleSubmit}
        className="grid grid-cols-1 sm:grid-cols-2 gap-4 bg-white dark:bg-gray-900 p-6 rounded-xl border border-gray-100 dark:border-gray-800 shadow-sm mb-8"
      >
        <div className="sm:col-span-2">
          <label className="text-sm font-medium text-gray-700 dark:text-gray-300">Technology</label>
          <input
            type="text"
            name="technology"
            value={form.technology}
            onChange={handleChange}
            placeholder="e.g. React, Java, Spring Boot, SQL"
            className="mt-1 w-full px-4 py-2.5 rounded-lg border border-gray-300 dark:border-gray-700 bg-gray-50 dark:bg-gray-800 focus:ring-2 focus:ring-brand-500 focus:outline-none"
          />
        </div>

        <div>
          <label className="text-sm font-medium text-gray-700 dark:text-gray-300">Difficulty</label>
          <select
            name="difficulty"
            value={form.difficulty}
            onChange={handleChange}
            className="mt-1 w-full px-4 py-2.5 rounded-lg border border-gray-300 dark:border-gray-700 bg-gray-50 dark:bg-gray-800 focus:ring-2 focus:ring-brand-500 focus:outline-none"
          >
            {DIFFICULTIES.map((d) => (
              <option key={d} value={d}>{d}</option>
            ))}
          </select>
        </div>

        <div>
          <label className="text-sm font-medium text-gray-700 dark:text-gray-300">Experience</label>
          <select
            name="experience"
            value={form.experience}
            onChange={handleChange}
            className="mt-1 w-full px-4 py-2.5 rounded-lg border border-gray-300 dark:border-gray-700 bg-gray-50 dark:bg-gray-800 focus:ring-2 focus:ring-brand-500 focus:outline-none"
          >
            {EXPERIENCE_LEVELS.map((e) => (
              <option key={e} value={e}>{e}</option>
            ))}
          </select>
        </div>

        <div className="sm:col-span-2">
          <label className="text-sm font-medium text-gray-700 dark:text-gray-300">Number of Questions</label>
          <input
            type="number"
            name="count"
            min={3}
            max={20}
            value={form.count}
            onChange={handleChange}
            className="mt-1 w-full px-4 py-2.5 rounded-lg border border-gray-300 dark:border-gray-700 bg-gray-50 dark:bg-gray-800 focus:ring-2 focus:ring-brand-500 focus:outline-none"
          />
        </div>

        <div className="sm:col-span-2">
          <button
            type="submit"
            disabled={loading}
            className="w-full flex items-center justify-center gap-2 bg-brand-600 hover:bg-brand-700 text-white font-medium py-3 rounded-lg transition disabled:opacity-60"
          >
            {loading ? <Loader2 size={18} className="animate-spin" /> : <Wand2 size={18} />}
            {loading ? 'Generating with Gemini AI...' : 'Generate Questions'}
          </button>
        </div>
      </form>

      {result && (
        <div className="space-y-6">
          <div>
            <h2 className="text-lg font-semibold mb-3">
              {result.technology} · {result.difficulty} · {result.experience}
            </h2>
            <div className="space-y-3">
              {result.qaList.map((qa, idx) => (
                <QuestionCard key={idx} index={idx} question={qa.question} answer={qa.answer} />
              ))}
            </div>
          </div>

          {result.tips?.length > 0 && (
            <div className="bg-brand-50 dark:bg-gray-900 border border-brand-100 dark:border-gray-800 rounded-xl p-5">
              <h3 className="flex items-center gap-2 font-semibold text-brand-700 dark:text-brand-400 mb-3">
                <Lightbulb size={18} /> Interview Tips
              </h3>
              <ul className="list-disc list-inside space-y-1.5 text-sm text-gray-700 dark:text-gray-300">
                {result.tips.map((tip, idx) => (
                  <li key={idx}>{tip}</li>
                ))}
              </ul>
            </div>
          )}
        </div>
      )}
    </AppLayout>
  )
}
