class Level (t:Int){
  var grille: Array[Array[Int]] = Array.ofDim(t, t)
  for (i <- grille.indices){
    for (j <- grille(i).indices){
      if (i == 0 || j== 0 || i == t-1 || j == t-1){
        grille(i)(j) = 1
      }
    }

  }
  def ajoutrocher(n:Int,m:Int): Array[Array[Int]] = {
    grille(n)(m) = 1
    return grille
  }
  def afficher() : String ={
    println(grille.map(_.mkString(" ")).mkString("\n"))
    return grille.map(_.mkString(" ")).mkString("\n")
  }

  var startPos : Array[Int] = Array(2)

  def setStartPos(x : Int, y : Int): Unit = {
    startPos(0) = x
    startPos(1) = y
  }

}
