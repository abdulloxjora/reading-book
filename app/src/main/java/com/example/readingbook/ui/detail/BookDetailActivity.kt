package com.example.readingbook.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.readingbook.R
import com.example.readingbook.ReadingBookApp
import com.example.readingbook.data.Book
import com.example.readingbook.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding
    private var currentBook: Book? = null
    private var isFavorite: Boolean = false

    private val viewModel: BookDetailViewModel by viewModels {
        val app = application as ReadingBookApp
        BookDetailViewModelFactory(app.repository)
    }

    companion object {
        const val EXTRA_BOOK_ID = "extra_book_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bookId = intent.getStringExtra(EXTRA_BOOK_ID)
        if (bookId.isNullOrEmpty()) {
            Toast.makeText(this, "Xatolik: kitob topilmadi", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupToolbar(bookId)
        observeViewModel(bookId)
        viewModel.loadBook(bookId)
    }

    private fun setupToolbar(bookId: String) {
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_favorite -> {
                    toggleFavorite()
                    true
                }
                R.id.action_share -> {
                    shareBook()
                    true
                }
                else -> false
            }
        }

        // Favorite holatini kuzatish
        viewModel.isFavorite(bookId).observe(this) { fav ->
            isFavorite = fav
            updateFavoriteIcon()
        }
    }

    private fun observeViewModel(bookId: String) {
        viewModel.book.observe(this) { book ->
            book?.let {
                currentBook = it
                displayBook(it)
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.scrollView.visibility = if (isLoading) View.GONE else View.VISIBLE
        }

        viewModel.errorMessage.observe(this) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun displayBook(book: Book) {
        binding.toolbar.title = book.title
        binding.tvTitle.text = book.title
        binding.tvAuthor.text = book.authors
        binding.tvPublisher.text = book.publisher
        binding.tvPublishedDate.text = book.publishedDate
        binding.tvPages.text = if (book.pageCount > 0) "${book.pageCount} bet" else "—"
        binding.tvCategory.text = book.categories
        binding.tvLanguage.text = book.language
        binding.tvDescription.text = android.text.Html.fromHtml(
            book.description,
            android.text.Html.FROM_HTML_MODE_LEGACY
        )
        binding.tvRating.text = if (book.rating > 0) String.format("%.1f", book.rating) else "—"

        if (book.thumbnail.isNotEmpty()) {
            Glide.with(this)
                .load(book.thumbnail)
                .placeholder(R.drawable.ic_book)
                .error(R.drawable.ic_book)
                .into(binding.imgBookCover)
        } else {
            binding.imgBookCover.setImageResource(R.drawable.ic_book)
        }

        binding.btnReadMore.setOnClickListener {
            if (book.previewLink.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(book.previewLink))
                startActivity(intent)
            } else {
                Toast.makeText(this, "Havola mavjud emas", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun toggleFavorite() {
        val book = currentBook ?: return
        if (isFavorite) {
            viewModel.removeFromFavorites(book.id)
            Toast.makeText(this, getString(R.string.removed_from_favorites), Toast.LENGTH_SHORT).show()
        } else {
            viewModel.addToFavorites(book)
            Toast.makeText(this, getString(R.string.added_to_favorites), Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateFavoriteIcon() {
        val menu = binding.toolbar.menu
        val favoriteItem = menu.findItem(R.id.action_favorite)
        favoriteItem?.setIcon(
            if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
        )
        favoriteItem?.title = if (isFavorite) {
            getString(R.string.remove_from_favorites)
        } else {
            getString(R.string.add_to_favorites)
        }
    }

    private fun shareBook() {
        val book = currentBook ?: return
        val shareText = "📚 ${book.title}\n👤 ${book.authors}\n\n${book.previewLink}"
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(shareIntent, "Kitobni ulashish"))
    }
}