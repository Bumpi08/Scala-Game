import hevs.graphics.FunGraphics

object main extends App{
   def affichetableau(t : Int) {

    var table: Array[Array[Int]] = Array.ofDim(t, t)
    for (i <- table.indices){
      for (j <- table(i).indices){
        if (i == 0 || j== 0 || i == t-1 || j == t-1){
          table(i)(j) = 1
        }
      }

    }
     println(table.map(_.mkString(" ")).mkString("\n"))
  }
  affichetableau(10)


}
