package com.example.pr_17

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.content.ContentValues

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DBHelper(this)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNum1 = findViewById<EditText>(R.id.etNum1)
        val etNum2 = findViewById<EditText>(R.id.etNum2)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnRead = findViewById<Button>(R.id.btnRead)
        val btnClear = findViewById<Button>(R.id.btnClear)

        btnAdd.setOnClickListener {
            val db = dbHelper.writableDatabase
            val cv = ContentValues()

            val name = etName.text.toString()
            val email = etEmail.text.toString()

            val num1 = etNum1.text.toString().toIntOrNull() ?: 0
            val num2 = etNum2.text.toString().toIntOrNull() ?: 0

            cv.put("name", name)
            cv.put("email", email)
            cv.put("num1", num1)
            cv.put("num2", num2)

            val id = db.insert("mytable", null, cv)
            tvOutput.text = "Добавлено, id = $id"

            db.close()
        }


        btnRead.setOnClickListener {
            val db = dbHelper.readableDatabase
            val c = db.query("mytable", null, null, null, null, null, null)

            val sb = StringBuilder()

            if (c.moveToFirst()) {
                do {
                    sb.append(
                        "ID=${c.getInt(0)}, " +
                                "name=${c.getString(1)}, " +
                                "email=${c.getString(2)}, " +
                                "num1=${c.getInt(3)}, " +
                                "num2=${c.getInt(4)}\n"
                    )
                } while (c.moveToNext())
            } else {
                sb.append("0 rows")
            }

            tvOutput.text = sb.toString()
            c.close()
            db.close()
        }

        btnClear.setOnClickListener {
            val db = dbHelper.writableDatabase
            val count = db.delete("mytable", null, null)
            tvOutput.text = "Удалено строк: $count"
            db.close()
        }
    }
}
