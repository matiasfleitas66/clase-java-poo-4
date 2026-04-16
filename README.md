# clase-java-poo-3

¿Qué tipo de relación existe entre `Order` y `Product`?

R: Existe una relacion de asociación (`Order` -> `Product`) y composición (`Product` -> `Order`)

¿Qué significa el rombo negro (♦) en el diagrama?

R: Significa que `Product` depende de `Order` para existir

¿Cuál es la cardinalidad entre `Order` y `Product`?

R: Es de uno o mas

¿Puede existir un `Product` sin un `Order` según este modelo?

R: No, por la relacion de composición

¿Puede un `Order` existir sin productos?

R: No, por que se especifica que se requieren 1 o mas productos

¿Tiene sentido que un `Product` pertenezca a un solo `Order`? ¿Por qué?

R: Si, porque cada instancia de un producto solo deberia pertenecer a una sola orden

¿Podría el mismo `Product` estar en varios pedidos en la vida real?

R: Si cada `Product` se representan como instancias diferente, no. Pero si se asume que solo hay una instancia de `Product` para todos los mismos productos, si.

¿La relación debería ser composición o agregación? Justificar.

R: Para mi deberia ser de agregación ya que entonces un producto podria existir por si mismo y representar sus atributos para otros fines que no sean ser ordenados para comprarse.

¿Qué responsabilidad tiene el método `addProduct(Product)`?

R: Añadir una instancia de `Product` al array interno de una instancia de `Order`

¿Cómo controla `Order` la cantidad máxima de productos (`maxProducts`)?

R: Se comprueba al intentar añadir un producto en `addProduct(Product)`

¿Qué pasaría si se intenta agregar más productos que el máximo permitido?

R: Se ignoraria la accion y el producto no seria añadido

¿Dónde debería validarse el precio de un producto?

R: En el setter del precio `setPrice(double)`, asumiendo que tambien es usado en el constructor

¿Es correcto que Product tenga un atributo `countProduct`?

R: No, ya que el resto del modelo sugiere que los productos se cuentan añadiendo instancias multiples del mismo producto y la instancia de la orden se encarga de contarlos

¿Falta alguna clase para modelar mejor el problema?

R: No que yo vea

¿Qué cambiarías en el modelo para hacerlo más realista?

R: Quizas la clase de orden deberia tener mas atributos para saber a detalle datos legales, importantes o que seria util asignar y mantener
