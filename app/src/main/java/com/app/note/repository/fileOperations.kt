package com.app.note.repository

import android.content.Context
import android.net.Uri
import com.app.note.source.roomDatabase.TodoTable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeToSequence


class fileOperations(
    private  val  context : Context,
    private val todoRepo: todoRepo
) {

    suspend fun writeToFile(URI : Uri?){


        withContext(Dispatchers.IO){

            try {
                if(URI != null){

                    val json=Json { prettyPrint = true }
                    val batchSize = 1000

                    val file = context.contentResolver.openOutputStream(URI,"wt")?.bufferedWriter(
                        Charsets.UTF_8
                    ).use { writer ->

                            writer?.write("[\n")
                            var offset = 0
                            var firstItem = true

                            while (true){

                                val data = todoRepo.getAllTodowithPagination(batchSize,offset)

                                if(data.isEmpty()){break}

                                data.forEachIndexed { index, todo ->

                                    if(!firstItem){
                                        writer?.write(",\n")
                                    }
                                    writer?.write(json.encodeToString(todo))
                                    firstItem = false
                                }


                                offset+=batchSize


                            }

                            writer?.write("\n]")

                    }

                }else{
                    return@withContext
                }

            }catch (e : Exception){
                e.printStackTrace()
            }
        }

    }
    @OptIn(ExperimentalSerializationApi::class)
    suspend fun readFromFile(URI: Uri?) =withContext(Dispatchers.IO){

        try {

            if(URI != null){

                context.contentResolver.openInputStream(URI)?.use {inputStream ->

                    if(inputStream != null){

                            inputStream.use {stream ->

                                val data = Json.decodeToSequence<TodoTable>(stream)
                                val batch = mutableListOf<TodoTable>()

                                for(notes in data){
                                    batch.add(notes)

                                    if(batch.size === 1000){
                                        todoRepo.insertAllTodo(batch)
                                        batch.clear()
                                    }
                                }

                                if(batch.isNotEmpty()){
                                    todoRepo.insertAllTodo(batch)
                                }

                            }

                    }

                }
            }else{
                return@withContext
            }
        }catch (e : Exception){
            e.printStackTrace()
        }
    }


}