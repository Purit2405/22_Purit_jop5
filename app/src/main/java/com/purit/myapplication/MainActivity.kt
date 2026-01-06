package com.purit.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvWarning = findViewById<TextView>(R.id.tvWarning)
        val btnWarn = findViewById<Button>(R.id.btnWarn)

        val warnings = arrayOf(
            "ไม่อ่านวันนี้ อีก 5 ปีมานั่งเสียใจเอง",
            "คนอื่นอ่านอยู่ แต่คุณกำลังผัดวัน",
            "ความฝันไม่วิ่งเข้าหาคนขี้เกียจ",
            "ไม่อ่านหนังสือ = ไม่มีตัวเลือกในชีวิต",
            "อนาคตจะลำบาก เพราะวันนี้ไม่ลำบาก",
            "ถ้าไม่อ่าน ก็อย่าบ่นว่าชีวิตไม่ไปไหน",
            "อ่านวันนี้ เหนื่อยวันนี้ สบายทั้งชีวิต",
            "ไม่มีใครดูถูกคนขยัน นอกจากตัวเอง"
        )

        btnWarn.setOnClickListener {
            val randomIndex = Random.nextInt(warnings.size)
            tvWarning.text = warnings[randomIndex]
        }
    }
}
