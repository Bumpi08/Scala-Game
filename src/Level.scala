class Level (t:Int){
  var table: Array[Array[Int]] = Array.ofDim(t, t)
  for (i <- table.indices){
    for (j <- table(i).indices){
      if (i == 0 || j== 0 || i == t-1 || j == t-1){
        table(i)(j) = 1
      }
    }

  }
  def ajoutrocher(n:Int,m:Int): Array[Array[Int]] = {
    table(n)(m) = 1
    return table
  }
  def afficher() : String ={
    println(table.map(_.mkString(" ")).mkString("\n"))
    return table.map(_.mkString(" ")).mkString("\n")
  }


}
