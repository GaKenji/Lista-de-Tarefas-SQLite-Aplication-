package BancoDeDados;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TaskDAO implements ITaskDAO{
    private SQLiteDatabase leitura;
    private SQLiteDatabase escrita;
    private DBHelper dbHelper;
    
    public TaskDAO(Context context){
        dbHelper = new DBHelper(context);
        this.leitura = dbHelper.getReadableDatabase();
        this.escrita = dbHelper.getWritableDatabase();
    }

    @SuppressLint("Range")
    private List<ContentValues> pesquisar(String sql, String where[]){
        List <ContentValues> lista = new ArrayList<>();
        Cursor cursor = this.leitura.rawQuery(sql, where);
        if(cursor.moveToFirst()){
            do{
                ContentValues cValues = new ContentValues();
                // Recupera os índices das colunas e depois seus valores
                cValues.put("id", cursor.getInt(cursor.getColumnIndex("id")));
                cValues.put("tarefa", cursor.getString(cursor.getColumnIndex("tarefa")));
                lista.add(cValues);
            }while(cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public List<ContentValues> listar(){
        String sqlComand = "SELECT * FROM Tasks ORDER BY id";
        String where[] = null;
        return pesquisar(sqlComand, where);
    }
    public long inserir(ContentValues contValues){
        return this.escrita.insert("Tasks", null, contValues);
    }
    public void alteraRegistro(int id, String tarefas){
        ContentValues contValues = new ContentValues();
        String where = "id=?";
        String [] whereArgs = new String[]{String.valueOf(id)};
        contValues.put("tarefa", tarefas);
        this.escrita.update("Tasks", contValues, where, whereArgs);
    }
    public void deletarRegistro(int id){
        String where = "id=?";
        String [] whereArgs = new String[]{String.valueOf(id)};
        int retorno = this.escrita.delete("Tasks", where, whereArgs);
    }
}
