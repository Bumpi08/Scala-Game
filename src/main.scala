import hevs.graphics.FunGraphics
import java.awt.{Color, Rectangle}

object main extends App{

  def drawLevel(fg : FunGraphics, lvl : Level): Unit = {
    for(i <- lvl.grille.indices){
      for (j <- lvl.grille(0).indices){
        if(lvl.grille(i)(j) == 1) {
          fg.drawFillRect(20*i, 20*j, 20, 20)
        }
      }
    }
  }

  var level1 : Level = new Level(8)
  level1.ajoutrocher(5,5)
  level1.ajoutrocher(6,6)
  level1.afficher()

  var player : Array[Int] = new Array(2)


  var fg = new FunGraphics(500,500)
  fg.setColor(Color.black)
  drawLevel(fg, level1)






}
