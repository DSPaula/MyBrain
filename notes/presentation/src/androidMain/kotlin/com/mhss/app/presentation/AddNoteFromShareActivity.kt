package com.mhss.app.presentation

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.mhss.app.datetime.now
import com.mhss.app.domain.model.Note
import com.mhss.app.domain.use_case.UpsertNoteUseCase
import com.mhss.app.ui.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.android.ext.android.inject

class AddNoteFromShareActivity : ComponentActivity() {
    private val upsertNote: UpsertNoteUseCase by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent.action != Intent.ACTION_SEND || intent.type != "text/plain") {
            finish()
            return
        }

        val content = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (content.isNullOrBlank()) {
            Toast.makeText(this, getString(R.string.error_empty_title), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val title = intent.getStringExtra(Intent.EXTRA_SUBJECT).orEmpty()
        val preview = title.ifBlank { content }.take(240)
        val dialog = AlertDialog.Builder(this)
            .setTitle(R.string.confirm_shared_content_title)
            .setMessage(getString(R.string.confirm_save_note_message, preview))
            .setNegativeButton(R.string.cancel) { _, _ -> finish() }
            .setPositiveButton(R.string.save) { _, _ ->
                lifecycleScope.launch {
                    try {
                        withContext(Dispatchers.IO) {
                            upsertNote(Note(
                                title = title,
                                content = content,
                                createdDate = now(),
                                updatedDate = now()
                            ))
                        }
                        Toast.makeText(this@AddNoteFromShareActivity, getString(R.string.added_note), Toast.LENGTH_SHORT).show()
                    } catch (_: Exception) {
                        Toast.makeText(this@AddNoteFromShareActivity, getString(R.string.share_save_failed), Toast.LENGTH_SHORT).show()
                    } finally {
                        finish()
                    }
                }
            }
            .setOnCancelListener { finish() }
            .create()
        dialog.setOnShowListener { dialog.window?.decorView?.setFilterTouchesWhenObscured(true) }
        dialog.show()
    }
}
