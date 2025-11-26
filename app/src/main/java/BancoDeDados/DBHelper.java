package BancoDeDados;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TaskHelper";
    private static final int DATABASE_VERSION = 1;
    private final String CREATE_TABLE_TASKS = "CREATE TABLE Tasks(" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "tarefa TEXT);";

    public DBHelper(@Nullable Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    public void onCreate(SQLiteDatabase baseDeDados){
        baseDeDados.execSQL(CREATE_TABLE_TASKS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase baseDeDados, int oldVersion, int newVersion) {
        baseDeDados.execSQL("DROP TABLE IF EXISTS Tasks");
        onCreate(baseDeDados);
    }
}
