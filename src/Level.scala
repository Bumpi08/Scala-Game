/** IDS des differents objets sur le niveau
 * 0 : case vide
 * 1 : rocher
 * 2 : position de départ
 * 3 : position d'arrivée
 */


class Level (val size:Int, val startPos: (Int, Int)=(1,1)){
  var grille: Array[Array[Int]] = Array.ofDim(size, size)
  for (i <- grille.indices){
    for (j <- grille(i).indices){
      if (i == 0 || j== 0 || i == size-1 || j == size-1){
        grille(i)(j) = 1
      }
    }
  }

  def ajoutrocher(n:Int,m:Int): Array[Array[Int]] = {
    grille(n)(m) = 1
    return grille
  }
  def afficher() : String ={
    println(grille.map(_.mkString("  ")).mkString("\n"))
    return grille.map(_.mkString("  ")).mkString("\n")
  }


  grille(startPos._1)(startPos._2) = 2
  var goal : (Int,Int) = (size-1, size-1)
  def setGoalPos(x : Int, y : Int): Unit = {
    goal = (x,y)
    grille(x)(y) = 3
  }

}