//map transform each element in the list
//return the new list with the transformed elemetn
fun map(){
    var list1=listOf(1,3,3);
    var list2=list1.map(){it*3}
    println(list2)
}
//flatten() returns a single list of all the elements of nested collections.
fun flatten(){
    val numberSets = listOf(setOf(1, 2, 3), setOf(4, 5), setOf(1, 2))
    println(numberSets.flatten())

}
fun main(){
    map();
    flatten()
}