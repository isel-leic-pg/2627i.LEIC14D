fun List<Int>.mySum(): Int{
    var sum=0
    for (value in this)
        sum += value
    return sum
}