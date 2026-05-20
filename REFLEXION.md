# Reflexión

## 1. ¿Qué es un hilo y por qué Android tiene hilo principal?

Un hilo es una unidad de ejecución. Android tiene un hilo principal para manejar la interfaz gráfica y responder al usuario.

## 2. Diferencia entre Thread.sleep y delay

Thread.sleep bloquea completamente el hilo actual. Delay pausa la coroutine sin bloquear el hilo.

## 3. ¿Qué es viewModelScope?

Es un alcance de coroutines ligado al ViewModel y evita fugas de memoria.

## 4. Dispatchers.IO vs Dispatchers.Default

Dispatchers.IO se usa para red y bases de datos.
Dispatchers.Default para cálculos pesados.

## 5. ¿Paralelo o secuencia?

Si las tareas son independientes es mejor usar paralelo porque reduce el tiempo.

## 6. ¿Qué pasa si actualizas UI desde IO?

Puede producir errores porque la UI debe actualizarse desde el Main Thread.