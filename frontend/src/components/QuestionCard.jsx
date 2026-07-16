import { useState } from 'react'
import { ChevronDown } from 'lucide-react'

export default function QuestionCard({ index, question, answer }) {
  const [open, setOpen] = useState(false)

  return (
    <div className="border border-gray-200 dark:border-gray-800 rounded-xl overflow-hidden bg-white dark:bg-gray-900 shadow-sm">
      <button
        onClick={() => setOpen(!open)}
        className="w-full flex items-start justify-between gap-4 px-5 py-4 text-left"
      >
        <span className="font-medium text-gray-800 dark:text-gray-100">
          <span className="text-brand-600 dark:text-brand-400 mr-2">Q{index + 1}.</span>
          {question}
        </span>
        <ChevronDown
          size={18}
          className={`mt-1 shrink-0 text-gray-400 transition-transform ${open ? 'rotate-180' : ''}`}
        />
      </button>
      {open && (
        <div className="px-5 pb-4 text-sm text-gray-600 dark:text-gray-300 border-t border-gray-100 dark:border-gray-800 pt-3">
          {answer}
        </div>
      )}
    </div>
  )
}
