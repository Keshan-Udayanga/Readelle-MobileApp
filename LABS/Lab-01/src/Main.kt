fun pringAge(a:Int,b: String){
    println(b+" age = " + a)
}
fun printName(name: String){
    println(name)
}

fun forLoop(){
    for (i in 2 .. 20 step 6){
        print("$i ")
    }
    println()
    for(i in 0..10){
        print("$i ")
    }
    println()
    for(i in 0 until 10){
        print("$i ")
    }
}

class Student<T>(s:T,m:T){
    var sem=s
    var numOfModule=m

    fun printOut(){
        println("Semester $sem - Num of Modules = $numOfModule")
    }
}

// ---------------------------------
// check the number is prime number
fun checkPrimeNumber(num:Int):Boolean{
    if(num == 1) return false
    if(num == 2) return true
    if(num%2 == 0) return false

    for(i in 3..num-1){
        if(num%i == 0) return false
    }
    return true
}

fun main() {
//    pringAge(5,"Keshan")
//    forLoop()

    /*println(checkPrimeNumber(13))

    val family = mutableListOf<String>("Father","Mother","Sister")
    family.add("Brother")
    for(i in family){
        print("$i ")
    }

    var obj1 : Student<Int> = Student(2,6)
    obj1.printOut()

    var obj2  = Student("Two",5)
    obj2.printOut()*/

    val list = mutableListOf<Int>()
    for(i in 0 .. 100 step 3){
        list.add(i)
    }
    println(list[3])
    for(i in list){
        print("$i\t")
    }
    for(i in 0 until list.size){
        if(list[i]%2 == 0){
            list[i] = 999
        }
    }
    println(list[3])
    for(i in list){
        print("$i\t")
    }

}