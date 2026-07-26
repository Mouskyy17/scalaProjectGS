package pilote

import cars.Voiture
import mylist.{MyList, Cons, Nil}

/**
 * Enveloppe autour de MyList[Pilote] fournissant des opérations
 * spécifiques au contexte (filtrage par type de voiture, ajout, suppression).
 */
class ListPilotes(private var pilotes: MyList[Pilote]) {

  def toMyList: MyList[Pilote] = pilotes

  def toList: List[Pilote] = MyList.toScalaList(pilotes)

  def taille: Int = MyList.length(pilotes)

  /** Filtre les pilotes dont la voiture est du type donné (ex: "VoitureSport") */
  def filtrerParTypeVoiture(typeVoiture: String): ListPilotes =
    new ListPilotes(MyList.filter(pilotes, (p: Pilote) => p.voiture.typeVoiture == typeVoiture))

  /** Ajoute un pilote à la liste (en tête) */
  def ajouter(p: Pilote): ListPilotes = new ListPilotes(Cons(p, pilotes))

  /** Supprime (la première occurrence) d'un pilote de la liste */
  def supprimer(p: Pilote): ListPilotes = {
    def loop(l: MyList[Pilote]): MyList[Pilote] = l match {
      case Nil => Nil
      case Cons(h, t) if h == p => t
      case Cons(h, t) => Cons(h, loop(t))
    }
    new ListPilotes(loop(pilotes))
  }

  override def toString: String = toList.map(_.toString).mkString("\n")
}

object ListPilotes {
  def apply(pilotes: Pilote*): ListPilotes = new ListPilotes(MyList.fromScalaList(pilotes.toList))
  def empty: ListPilotes = new ListPilotes(Nil)
}
