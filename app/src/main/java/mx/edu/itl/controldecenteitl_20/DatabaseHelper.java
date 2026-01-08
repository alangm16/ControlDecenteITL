package mx.edu.itl.controldecenteitl_20;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "miBaseDeDatos";
    public static final int DATABASE_VERSION = 1;

    // Tabla Materia
    public static final String TABLE_MATERIA = "Materia";
    public static final String COLUMN_ID_MAT = "idMat";
    public static final String COLUMN_NOM_MATERIA = "NomMateria";

    // Tabla Actividad
    public static final String TABLE_ACTIVIDAD = "Actividad";
    public static final String COLUMN_ID_ACT = "idAct";
    public static final String COLUMN_ID_MAT_ACTIVIDAD = "idMat";
    public static final String COLUMN_ACT = "Act";

    // Tabla Alumno
    public static final String TABLE_ALUMNO = "Alumno";
    public static final String COLUMN_NO_CONTROL = "NoControl";
    public static final String COLUMN_NOMBRE_ALUMNO = "Nombre";

    // Tabla AluMat
    public static final String TABLE_ALUMNO_MATERIA = "AluMat";
    public static final String COLUMN_NO_CONTROL_ALUMNO_MAT = "NoControl";
    public static final String COLUMN_ID_MAT_ALUMNO_MAT = "idMat";

    // Tabla ActAlumno
    public static final String TABLE_ACTIVIDAD_ALUMNO = "ActAlumno";
    public static final String COLUMN_ID_ACT_ALUMNO = "idActAlumno";
    public static final String COLUMN_ID_ACT_ACT_ALUMNO = "idAct";
    public static final String COLUMN_NO_CONTROL_ACT_ALUMNO = "NoControl";
    public static final String COLUMN_COMPLETADA = "Completada";
    public static final String COLUMN_ID_MAT_ACT_ALUMNO = "idMat";

    // Sentencias SQL para crear las tablas
    public static final String CREATE_TABLE_MATERIA = "CREATE TABLE " + TABLE_MATERIA + " (" +
            COLUMN_ID_MAT + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOM_MATERIA + " TEXT NOT NULL);";

    public static final String CREATE_TABLE_ACTIVIDAD = "CREATE TABLE " + TABLE_ACTIVIDAD + " (" +
            COLUMN_ID_ACT + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID_MAT_ACTIVIDAD + " INTEGER REFERENCES " + TABLE_MATERIA + "(" + COLUMN_ID_MAT + "), " +
            COLUMN_ACT + " TEXT NOT NULL);";

    public static final String CREATE_TABLE_ALUMNO = "CREATE TABLE " + TABLE_ALUMNO + " (" +
            COLUMN_NO_CONTROL + " INTEGER PRIMARY KEY, " +
            COLUMN_NOMBRE_ALUMNO + " TEXT NOT NULL);";

    public static final String CREATE_TABLE_ALUMNO_MATERIA = "CREATE TABLE " + TABLE_ALUMNO_MATERIA + " (" +
            COLUMN_NO_CONTROL_ALUMNO_MAT + " INTEGER REFERENCES " + TABLE_ALUMNO + "(" + COLUMN_NO_CONTROL + "), " +
            COLUMN_ID_MAT_ALUMNO_MAT + " INTEGER REFERENCES " + TABLE_MATERIA + "(" + COLUMN_ID_MAT + "), " +
            "PRIMARY KEY (" + COLUMN_NO_CONTROL_ALUMNO_MAT + ", " + COLUMN_ID_MAT_ALUMNO_MAT + "));";

    public static final String CREATE_TABLE_ACTIVIDAD_ALUMNO = "CREATE TABLE " + TABLE_ACTIVIDAD_ALUMNO + " (" +
            COLUMN_ID_ACT_ALUMNO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ID_ACT_ACT_ALUMNO + " INTEGER REFERENCES " + TABLE_ACTIVIDAD + "(" + COLUMN_ID_ACT + "), " +
            COLUMN_NO_CONTROL_ACT_ALUMNO + " INTEGER REFERENCES " + TABLE_ALUMNO + "(" + COLUMN_NO_CONTROL + "), " +
            COLUMN_COMPLETADA + " INTEGER DEFAULT 0, " +
            COLUMN_ID_MAT_ACT_ALUMNO + " INTEGER REFERENCES " + TABLE_MATERIA + "(" + COLUMN_ID_MAT + "));";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_MATERIA);
        db.execSQL(CREATE_TABLE_ACTIVIDAD);
        db.execSQL(CREATE_TABLE_ALUMNO);
        db.execSQL(CREATE_TABLE_ALUMNO_MATERIA);
        db.execSQL(CREATE_TABLE_ACTIVIDAD_ALUMNO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Maneja la actualización de la base de datos si cambia la versión
        // Eliminacion y recreacion de las tablas
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVIDAD_ALUMNO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ALUMNO_MATERIA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVIDAD);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ALUMNO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MATERIA);
        onCreate(db);
    }

    // Método para agregar una nueva materia
    public boolean agregarMateria(String nombreMateria) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Verificar si la materia ya existe en la base de datos
        if (!materiaExiste(db, nombreMateria)) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_NOM_MATERIA, nombreMateria);

            long newRowId = db.insert(TABLE_MATERIA, null, values);
            db.close();

            return newRowId != -1;
        }

        db.close();
        return false;
    }

    // Método para verificar si una materia ya existe en la base de datos
    private boolean materiaExiste(SQLiteDatabase db, String nombreMateria) {
        String[] projection = {COLUMN_NOM_MATERIA};
        String selection = COLUMN_NOM_MATERIA + "=?";
        String[] selectionArgs = {nombreMateria};
        Cursor cursor = db.query(TABLE_MATERIA, projection, selection, selectionArgs, null, null, null);

        boolean existe = cursor.getCount() > 0;

        cursor.close();

        return existe;
    }

    // Método para editar el nombre de una materia
    public void editarMateria(String nombreMateriaAnterior, String nuevoNombreMateria) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOM_MATERIA, nuevoNombreMateria);
        String whereClause = COLUMN_NOM_MATERIA + "=?";
        String[] whereArgs = {nombreMateriaAnterior};
        db.update(TABLE_MATERIA, values, whereClause, whereArgs);
        db.close();
    }

    // Método para eliminar una materia
    public void eliminarMateria(String nombreMateria) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = COLUMN_NOM_MATERIA + "=?";
        String[] whereArgs = {nombreMateria};
        db.delete(TABLE_MATERIA, whereClause, whereArgs);
        // También puedes eliminar registros relacionados en otras tablas si es necesario
        // (por ejemplo, registros en TABLE_ACTIVIDAD relacionados con la materia)
        db.close();
    }

    // Método para agregar una nueva actividad
    public boolean agregarActividad(int idMateria, String nombreActividad) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_ID_MAT_ACTIVIDAD, idMateria);
        values.put(COLUMN_ACT, nombreActividad);

        long newRowId = db.insert(TABLE_ACTIVIDAD, null, values);
        db.close();

        return newRowId != -1;
    }

    // Método para editar el nombre de una actividad
    public void editarActividad(int idActividad, String nuevoNombreActividad) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ACT, nuevoNombreActividad);
        String whereClause = COLUMN_ID_ACT + "=?";
        String[] whereArgs = {String.valueOf(idActividad)};
        db.update(TABLE_ACTIVIDAD, values, whereClause, whereArgs);
        db.close();
    }

    // Método para eliminar una actividad
    public void eliminarActividad(int idActividad) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = COLUMN_ID_ACT + "=?";
        String[] whereArgs = {String.valueOf(idActividad)};
        db.delete(TABLE_ACTIVIDAD, whereClause, whereArgs);
        // También puedes eliminar registros relacionados en otras tablas si es necesario
        // (por ejemplo, registros en TABLE_ACTIVIDAD_ALUMNO relacionados con la actividad)
        db.close();
    }

    // Método para verificar si una actividad ya existe en la base de datos
    private boolean actividadExiste(SQLiteDatabase db, int idMateria, String nombreActividad) {
        String[] projection = {COLUMN_ACT};
        String selection = COLUMN_ID_MAT_ACTIVIDAD + "=? AND " + COLUMN_ACT + "=?";
        String[] selectionArgs = {String.valueOf(idMateria), nombreActividad};
        Cursor cursor = db.query(TABLE_ACTIVIDAD, projection, selection, selectionArgs, null, null, null);

        boolean existe = cursor.getCount() > 0;

        cursor.close();

        return existe;
    }

    // Método para agregar un nuevo alumno
    public boolean agregarAlumno(int noControl, String nombreAlumno) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Verificar si el alumno ya existe en la base de datos
        if (!alumnoExiste(db, noControl)) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_NO_CONTROL, noControl);
            values.put(COLUMN_NOMBRE_ALUMNO, nombreAlumno);

            long newRowId = db.insert(TABLE_ALUMNO, null, values);
            db.close();

            return newRowId != -1;
        }

        db.close();
        return false;
    }

    // Método para editar el nombre de un alumno
    public void editarAlumno(int noControl, String nuevoNombreAlumno) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE_ALUMNO, nuevoNombreAlumno);
        String whereClause = COLUMN_NO_CONTROL + "=?";
        String[] whereArgs = {String.valueOf(noControl)};
        db.update(TABLE_ALUMNO, values, whereClause, whereArgs);
        db.close();
    }

    // Método para eliminar un alumno
    public void eliminarAlumno(int noControl) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = COLUMN_NO_CONTROL + "=?";
        String[] whereArgs = {String.valueOf(noControl)};
        db.delete(TABLE_ALUMNO, whereClause, whereArgs);
        // También puedes eliminar registros relacionados en otras tablas si es necesario
        // (por ejemplo, registros en TABLE_ALUMNO_MATERIA o TABLE_ACTIVIDAD_ALUMNO relacionados con el alumno)
        db.close();
    }

    // Método para verificar si un alumno ya existe en la base de datos
    private boolean alumnoExiste(SQLiteDatabase db, int noControl) {
        String[] projection = {COLUMN_NO_CONTROL};
        String selection = COLUMN_NO_CONTROL + "=?";
        String[] selectionArgs = {String.valueOf(noControl)};
        Cursor cursor = db.query(TABLE_ALUMNO, projection, selection, selectionArgs, null, null, null);

        boolean existe = cursor.getCount() > 0;

        cursor.close();

        return existe;
    }

}

