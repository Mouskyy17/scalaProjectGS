package competition

/**
 * Represente un circuit de course.
 * difficulte : note de 1 (facile) à 10 (extrême)
 */
class Circuit(val nom: String, val lieu: String, val longueur: Double, val difficulte: Int) {

  require(difficulte >= 1 && difficulte <= 10, s"la difficulté doit être comprise entre 1 et 10, reçu=$difficulte")

  override def toString: String =
    f"Circuit($nom, lieu=$lieu, longueur=${longueur}%.2fkm, difficulte=$difficulte/10)"
}

object Circuit {
  def apply(nom: String, lieu: String, longueur: Double, difficulte: Int): Circuit =
    new Circuit(nom, lieu, longueur, difficulte)
}
