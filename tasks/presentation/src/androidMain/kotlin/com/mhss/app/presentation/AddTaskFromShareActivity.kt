package com.mhss.app.presentation

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.mhss.app.ui.R
import org.koin.androidx.viewmodel.ext.android.viewModel

class AddTaskFromShareActivity : ComponentActivity() {
    private val viewModel: TasksViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent.action != Intent.ACTION_SEND || intent.type != "text/plain") {
            finish()
            return
        }

        val title = intent.getStringExtra(Intent.EXTRA_TEXT)?.trim()
        if (title.isNullOrBlank()) {
            Toast.makeText(this, getString(R.string.error_empty_title), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val dialog = AlertDialog.Builder(this)
            .setTitle(R.string.confirm_shared_content_title)
            .setMessage(getString(R.string.confirm_save_task_message, title.take(240)))
            .setNegativeButton(R.string.cancel) { _, _ -> finish() }
            .setPositiveButton(R.string.save) { _, _ ->
                viewModel.onEvent(TaskEvent.AddTask(AddTaskInput(title)))
                Toast.makeText(this, getString(R.string.added_task), Toast.LENGTH_SHORT).show()
                finish()
            }
            .setOnCancelListener { finish() }
            .create()
        dialog.setOnShowListener { dialog.window?.decorView?.setFilterTouchesWhenObscured(true) }
        dialog.show()
    }
}
