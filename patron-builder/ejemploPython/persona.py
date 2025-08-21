class Persona:
    def __init__(self, nombre, apellido, edad=0, ciudad="", profesion=""):
        self.nombre = nombre
        self.apellido = apellido
        self.edad = edad
        self.ciudad = ciudad
        self.profesion = profesion

    def __str__(self):
        return f"{self.nombre} {self.apellido}, {self.edad} años, {self.profesion} de {self.ciudad}"


# Python soporta parámetros opcionales en el constructor
persona = Persona(
    nombre="Homero",
    apellido="Simpson",
    edad=39,
    ciudad="Springfield",
    profesion="Trabajador de la planta nuclear"
)
print(persona)
