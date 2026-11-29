package com.example.poemapp.Ui
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poemapp.Data.DBHelper
import com.example.poemapp.R

class TagActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tag)

        val theme = intent.getStringExtra("theme") ?: ""
        findViewById<TextView>(R.id.tvTagTitle).text = "主题 · $theme"

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        val list = DBHelper(this).queryPoemsByTheme(theme)

        val rv = findViewById<RecyclerView>(R.id.rvTagPoems)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        if (list.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE; rv.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE; rv.visibility = View.VISIBLE
        }

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = PoemAdapter(list) { poem ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("poemId", poem.id)
            startActivity(intent)
        }
    }
}