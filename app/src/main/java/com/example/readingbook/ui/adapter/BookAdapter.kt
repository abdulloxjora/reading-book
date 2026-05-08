package com.example.readingbook.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.readingbook.R
import com.example.readingbook.data.Book
import com.example.readingbook.databinding.ItemBookBinding

/**
 * Kitoblar ro'yxati uchun RecyclerView Adapter.
 * ListAdapter + DiffUtil bilan optimallashtirilgan.
 */
class BookAdapter(
    private val onBookClick: (Book) -> Unit
) : ListAdapter<Book, BookAdapter.BookViewHolder>(BookDiffCallback()) {

    inner class BookViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.tvTitle.text = book.title
            binding.tvAuthor.text = book.authors
            binding.tvCategory.text = book.categories.split(",").firstOrNull()?.trim() ?: "Umumiy"

            // Reyting
            binding.tvRating.text = if (book.rating > 0) {
                String.format("%.1f", book.rating)
            } else {
                "—"
            }

            // Sahifalar soni
            binding.tvPages.text = if (book.pageCount > 0) {
                "${book.pageCount} bet"
            } else {
                ""
            }

            // Rasm yuklash (Glide orqali)
            if (book.thumbnail.isNotEmpty()) {
                Glide.with(binding.imgBookCover.context)
                    .load(book.thumbnail)
                    .placeholder(R.drawable.ic_book)
                    .error(R.drawable.ic_book)
                    .into(binding.imgBookCover)
            } else {
                binding.imgBookCover.setImageResource(R.drawable.ic_book)
            }

            // Kartaga bosilganda
            binding.root.setOnClickListener {
                onBookClick(book)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * DiffUtil - ro'yxat o'zgarishlarini optimal aniqlash uchun.
     */
    class BookDiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Book, newItem: Book): Boolean {
            return oldItem == newItem
        }
    }
}