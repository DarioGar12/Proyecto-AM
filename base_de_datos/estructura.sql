CREATE TABLE IF NOT EXISTS productos (
    _id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    categoria TEXT NOT NULL,
    precio REAL NOT NULL CHECK (precio > 0),
    cantidad INTEGER NOT NULL CHECK (cantidad >= 0)
);
