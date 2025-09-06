package com.example.final_one

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.final_one.databinding.ActivityMainBinding
// import kotlinx.android.synthetic.main.activity_main.* // id를 바로 사용할 수 있도록 import


class MainActivity : AppCompatActivity() {
    var database: SQLiteDatabase? = null
    val databaseName = "people"
    val tableName = "student"
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.doButton1.setOnClickListener{
            createDatabase()
        }
        binding.doButton2.setOnClickListener{
            createTable()
        }
        binding.doButton3.setOnClickListener{
            addData()
        }
        binding.doButton4.setOnClickListener{
            updateData()
        }
        binding.doButton5.setOnClickListener{
            queryData()
        }
        binding.doButton6.setOnClickListener{
            deleteData()
        }
    }

    // 데이터 베이스 생성
    fun createDatabase(){
        database = openOrCreateDatabase(databaseName, MODE_PRIVATE, null)
        binding.output1.append("데이터베이스 생성 또는 오픈함\n")
    }

    // 테이블 생성
    fun createTable(){
        if(database == null){
            binding.output1.append("데이터베이스를 먼저 오픈하세요.\n")
            return
        }
        database?.execSQL("DROP TABLE IF EXISTS ${tableName}")
        val sql = "create table if not exists ${tableName} " +
                "(_id integer PRIMARY KEY autoincrement, " +
                "name text,  " +
                "age integer, " +
                "mobile text)"
        database?.execSQL(sql)
        binding.output1.append("테이블 생성함\n")
    }

    // 데이터 추가
    fun addData(){
        if (database == null){
            binding.output1.append("데이터베이스를 먼저 오픈하세요.\n")
            return
        }
        val sql = "insert into ${tableName}(name, age, mobile)" +
                "values" +
                "('john', '20', '010-0000-0000')"
        database?.execSQL(sql)
        binding.output1.append("데이터 추가함\n")
    }

    fun updateData() {
        if (database == null){
            binding.output1.append("데이터베이스를 먼저 오픈하세요.\n")
            return
        }
        val values = ContentValues()
        values.put("name", "mike")
        values.put("age", "24")
        values.put("mobile", "010-4000-4000")
        val arr: Array<String> = arrayOf("john")
        database?.update(tableName, values, "name=?", arr)
        binding.output1.append("데이터 갱신\n")
    }

    // 데이터 조회
    fun queryData(){
        if(database == null){
            binding.output1.append("데이터베이스를 먼저 오픈하세요.\n")
            return
        }
        val sql = "select _id, name, age, mobile from ${tableName}"
        val cursor = database?.rawQuery(sql, null)
        if(cursor != null) {
            for (index in 0 until cursor.count) {
                cursor.moveToNext()
                val id = cursor.getInt(0)
                val name = cursor.getString(1)
                val age = cursor.getInt(2)
                val mobile = cursor.getString(3)
                binding.output1.append("레코드#${index} : " + "$id, $name, $age, $mobile\n ")
            }
            cursor.close()
        }
        binding.output1.append("데이터 조회 결과\n")
    }

    fun deleteData() {
        if(database == null){
            binding.output1.append("데이터베이스를 먼저 오픈하세요.\n")
            return
        }
        val sql = "select _id, name, age, mobile from ${tableName}"
        val cursor = database?.rawQuery(sql, null)
        if(cursor != null) {
            cursor.count
            val count = cursor.count
            cursor.close()

            val delete = "delete from ${tableName} where _id = ${count}"
            database?.execSQL(delete)
            binding.output1.append("데이터 삭제\n")
        }
    }
}