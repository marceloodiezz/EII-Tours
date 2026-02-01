# 🎢 EII-TOURS
Aplicación de escritorio (Java + Swing) que simula un **punto de venta** de una agencia de viajes especializada en **parques temáticos**, permitiendo consultar catálogos de parques y alojamientos y realizar una **reserva** completa (entradas y/o alojamiento).

<img width="550" alt="Inicio" src="https://github.com/user-attachments/assets/4ee344b6-e877-4509-abbd-adae2e2326d6" />

Cada vez que se inicie la aplicación, el sistema genera una oferta del 15% y la aplica a uno de los parques temáticos del catálogo, incluidos los alojamientos asociados al parque.

## Ventanas de la aplicación

### Catálogo de Parques Temáticos
<img width="500" alt="Catálogo Parques Temáticos" src="https://github.com/user-attachments/assets/0117d4e2-03b7-4f9b-8419-17cffaf76bf2" />

Ventana que muestra los parques disponibles para hacer la reserva, con una breve información sobre cada uno de ellos.

En el catálogo se puede buscar un parque específico por nombre, o filtrar los parques dependiendo del precio (adulto) o país donde se ubiquen.

### Catálogo de Alojamientos
<img width="550" alt="Catálogo Alojamientos" src="https://github.com/user-attachments/assets/faeb915f-3fc0-4f1a-8edc-9fce8bd33ba9" />

Ventana que muestra los alojamientos disponibles para hacer la reserva, con una breve información sobre cada uno de ellos.

En el catálogo se puede buscar un alojamiento específico por nombre, o filtrar los alojamientos dependiendo del precio o por el tipo de alojamiento .

### Detalle
<img width="300" alt="Detalle Parque Temático" src="https://github.com/user-attachments/assets/fc663460-ee5b-4ab1-b3f9-b1b257ce0df7" />
<img width="300" alt="Detalle Alojamiento" src="https://github.com/user-attachments/assets/744cf7a2-165c-4ee6-95b3-0918d855bef9" />

Ventana que muestra información más detallada sobre el parque temático o alojamiento escogido, antes de pasar al proceso de reserva.

### Reserva de Entradas
<img width="550" alt="Reserva Parque Temático" src="https://github.com/user-attachments/assets/e1036a5c-b496-4de3-86a9-039a07b71fe1" />

Ventana donde se introducen los datos necesarios sobre la reserva del parque temático escogido.
- Fecha de inicio y de fin
- Número de adultos
- Número de niños

### Reserva de Alojamiento
<img width="550" alt="Reserva Alojamiento" src="https://github.com/user-attachments/assets/f9776128-de68-4ddb-8c62-e4e2a26516c6" />

Ventana donde se introducen los datos necesarios sobre la reserva del alojamiento escogido.
- Fecha de entrada y de salida
- Número de personas
- Número de habitaciones
  - Hotel: máximo 2 personas por habitación
  - Apartamento / Apartahotel: Máximo 4 personas por alojamiento

### Reserva Extra
<img width="550" alt="Reserva Extra" src="https://github.com/user-attachments/assets/fe7aa62e-7d57-4d30-bcf1-9873ac2ff7df" />

Una vez se hayan introducidos los datos sobre la reserva del parque temático o del alojameinto, se muestra un resumen de la reserva actual.

Se ofrece añadir a la reserva una segunda parte:
- En caso de haber reservado ya parque temático, se podrá añadir un alojamiento asociado a ese parque.
- En caso de haber reservado ya alojamiento, se podrá añadir el parque temático asociado a ese alojameinto.
- En caso de haber reservado ambos, ya no se podrá añadir nada más.

### Formalización
<img width="550" alt="Datos Registro" src="https://github.com/user-attachments/assets/1f0e68b3-1c59-479c-b3c4-acd04ec0885d" />

Ventana donde el cliente deberá introducir los datos de registro necesarios:
- Nombre y apellidos
- Documento Identificativo (DNI o Pasaporte)
- Comentarios sobre la reserva

### Resumen Reserva
<img width="550" alt="Resumen Final" src="https://github.com/user-attachments/assets/8d1cb2b4-9a10-47c6-8d44-5177bb2dad75" />

Antes de finalizar el proceso, el cliente podrá comprobar que todos los datos de la reserva son los correctos.

### Juego
<img width="550" alt="Juego" src="https://github.com/user-attachments/assets/8c2ad91a-5aae-419a-86f8-86c294f1ab09" />

Al acabar la reserva, se muestra un pequeño juego en el que el usuario podrá ganar un bono de 100€ para la siguiente reserva.

El juego consiste en un tablero de 5 casillas, donde solo 1 contiene el premio con el bono.

---

## Internacionalización
La aplicación da soporte al español e inglés, adaptándose al idioma del sistema.

---

## Notas
Se puede encontrar el ZIP del proyecto ya preparado para importar en Eclipse en la sección **Releases**.
- Descarga aquí: https://github.com/marceloodiezz/EII-Tours/releases/latest
