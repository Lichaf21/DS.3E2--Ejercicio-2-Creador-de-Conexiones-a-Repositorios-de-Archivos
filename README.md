# DS.3E2-ej1

Explicación y Razonamiento de la Solución

En este ejercicio, la aplicación necesita guardar y recuperar archivos tanto en el disco local como en un servidor en la nube. Como la forma de guardar en cada medio es totalmente distinta pero la aplicación debe tratarlos de la misma manera, apliqué el patrón Factory Method.

El razonamiento fue el siguiente:

La interfaz (Almacenamiento): Define las operaciones básicas que cualquier conector debe tener (guardar y recuperar). Así, la lógica de negocio solo sabe que existe un servicio de almacenamiento, independientemente de dónde estén guardados físicamente los archivos.
Los conectores concretos (AlmacenamientoLocal y AlmacenamientoNube): Implementan la interfaz y contienen los detalles específicos de cada tecnología (escribir en el disco local versus subir a la nube).
El Creador Abstracto (CreadorAlmacenamiento): Contiene el método procesarArchivo con la lógica general para gestionar archivos y declara el método abstracto crearAlmacenamiento.
Las fábricas concretas (CreadorAlmacenamientoLocal y CreadorAlmacenamientoNube): Sobrescriben el método de fábrica para instanciar el conector correspondiente.

Con esto se logra separar por completo la selección del conector de la gestión de archivos: el cliente decide qué fábrica usar según las preferencias del usuario y la aplicación procesa el archivo sin acoplarse a los detalles del almacenamiento.

<img width="957" height="481" alt="image" src="https://github.com/user-attachments/assets/57e0fe59-69c3-4017-8b66-c856bf669049" />
