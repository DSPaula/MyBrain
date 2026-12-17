package com.mhss.app.presentation

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.mhss.app.datetime.now
import com.mhss.app.domain.model.Bookmark
import com.mhss.app.ui.R
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.uuid.Uuid

class SaveBookmarkActivity : ComponentActivity() {
    private val viewModel: BookmarksViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent.action != Intent.ACTION_SEND || intent.type != "text/plain") {
            finish()
            return
        }

        val url = intent.getStringExtra(Intent.EXTRA_TEXT)?.trim()
        if (url.isNullOrBlank() || !url.isValidUrl()) {
            Toast.makeText(this, getString(R.string.invalid_url), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val title = intent.getStringExtra(Intent.EXTRA_SUBJECT).orEmpty()
        val preview = title.ifBlank { url }.take(240)
        val dialog = AlertDialog.Builder(this)
            .setTitle(R.string.confirm_shared_content_title)
            .setMessage(getString(R.string.confirm_save_bookmark_message, preview))
            .setNegativeButton(R.string.cancel) { _, _ -> finish() }
            .setPositiveButton(R.string.save) { _, _ ->
                viewModel.onEvent(BookmarkEvent.AddBookmark(
                    Bookmark(
                        url = url,
                        title = title,
                        createdDate = now(),
                        updatedDate = now(),
                        id = Uuid.generateV7().toString()
                    )
                ))
                Toast.makeText(this, getString(R.string.bookmark_saved), Toast.LENGTH_SHORT).show()
                finish()
            }
            .setOnCancelListener { finish() }
            .create()
        dialog.setOnShowListener { dialog.window?.decorView?.setFilterTouchesWhenObscured(true) }
        dialog.show()
    }
}
