import hevs.graphics.FunGraphics
import java.awt.{Color, Rectangle}

object main extends App{

  def drawLevel(fg : FunGraphics, lvl : Level): Unit = {
    for(i <- lvl.grille.indices){
      for (j <- lvl.grille(0).indices){
        lvl.grille(i)(j) match {
          case 1 => fg.setColor(Color.black)
          case 2 => fg.setColor(Color.red)
          case _ => fg.setColor(Color.white)
        }
        fg.drawFillRect(50*i, 50*j, 50, 50)
      }
    }
  }

  var level1 : Level = Levels.level1
  var player : (Int,Int) = level1.startPos


  var fg = new FunGraphics(500,500)
  fg.setColor(Color.black)
  drawLevel(fg, level1)




}
