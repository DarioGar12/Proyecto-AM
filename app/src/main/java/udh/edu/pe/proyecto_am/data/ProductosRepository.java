package udh.edu.pe.proyecto_am.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import udh.edu.pe.proyecto_am.model.Producto;

public class ProductosRepository {
    private final ProductosDbHelper dbHelper;

    public ProductosRepository(Context context) {
        dbHelper = new ProductosDbHelper(context.getApplicationContext());
    }

    public long crear(Producto producto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long id = db.insert(ProductosDbHelper.TABLE_PRODUCTOS, null, contentValues(producto));
        db.close();
        return id;
    }

    public boolean actualizar(Producto producto) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int filas = db.update(ProductosDbHelper.TABLE_PRODUCTOS, contentValues(producto),
                ProductosDbHelper.COLUMN_ID + "=?",
                new String[]{String.valueOf(producto.getId())});
        db.close();
        return filas > 0;
    }

    public boolean eliminar(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int filas = db.delete(ProductosDbHelper.TABLE_PRODUCTOS,
                ProductosDbHelper.COLUMN_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return filas > 0;
    }

    public ArrayList<Producto> listar() {
        ArrayList<Producto> productos = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(ProductosDbHelper.TABLE_PRODUCTOS, null, null, null,
                null, null, ProductosDbHelper.COLUMN_NOMBRE + " ASC");
        while (cursor.moveToNext()) {
            productos.add(leer(cursor));
        }
        cursor.close();
        db.close();
        return productos;
    }

    public Producto buscarPorId(long id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(ProductosDbHelper.TABLE_PRODUCTOS, null,
                ProductosDbHelper.COLUMN_ID + "=?", new String[]{String.valueOf(id)},
                null, null, null);
        Producto producto = cursor.moveToFirst() ? leer(cursor) : null;
        cursor.close();
        db.close();
        return producto;
    }

    private ContentValues contentValues(Producto producto) {
        ContentValues values = new ContentValues();
        values.put(ProductosDbHelper.COLUMN_NOMBRE, producto.getNombre());
        values.put(ProductosDbHelper.COLUMN_CATEGORIA, producto.getCategoria());
        values.put(ProductosDbHelper.COLUMN_PRECIO, producto.getPrecio());
        values.put(ProductosDbHelper.COLUMN_CANTIDAD, producto.getCantidad());
        return values;
    }

    private Producto leer(Cursor cursor) {
        return new Producto(
                cursor.getLong(cursor.getColumnIndexOrThrow(ProductosDbHelper.COLUMN_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(ProductosDbHelper.COLUMN_NOMBRE)),
                cursor.getString(cursor.getColumnIndexOrThrow(ProductosDbHelper.COLUMN_CATEGORIA)),
                cursor.getDouble(cursor.getColumnIndexOrThrow(ProductosDbHelper.COLUMN_PRECIO)),
                cursor.getInt(cursor.getColumnIndexOrThrow(ProductosDbHelper.COLUMN_CANTIDAD)));
    }
}
