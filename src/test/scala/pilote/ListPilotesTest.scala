package pilote

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers
import cars.{VoitureClassic, VoitureSport}

class ListPilotesTest extends AnyFunSpec with Matchers {

  def alonso() = new Pilote("Alonso", "Fernando", 44, new VoitureSport(320, "911", 3.4, "6cyl", 150000, marque = "Porsche"), experience = 20)
  def ocon() = new Pilote("Ocon", "Esteban", 29, new VoitureClassic(200, "Clio", 7.0, "4cyl", 30000, marque = "Renault"), experience = 9)

  describe("ListPilotes") {

    it("taille should return the number of pilots in the list") {
      ListPilotes(alonso(), ocon()).taille shouldBe 2
    }
    it("taille of an empty ListPilotes should be 0") {
      ListPilotes.empty.taille shouldBe 0
    }

    it("filtrerParTypeVoiture should keep only pilots driving the given car type") {
      val liste = ListPilotes(alonso(), ocon())
      liste.filtrerParTypeVoiture("VoitureSport").taille shouldBe 1
    }
    it("filtrerParTypeVoiture should return an empty list when no pilot matches") {
      val liste = ListPilotes(alonso(), ocon())
      liste.filtrerParTypeVoiture("VoitureSuperSport").taille shouldBe 0
    }

    it("ajouter should increase the list size by 1") {
      val liste = ListPilotes(alonso())
      liste.ajouter(ocon()).taille shouldBe 2
    }
    it("ajouter should keep the previously added pilots") {
      val liste = ListPilotes(alonso())
      val nouveau = ocon()
      liste.ajouter(nouveau).toList should contain(nouveau)
    }

    it("supprimer should decrease the list size by 1 when the pilot is present") {
      val p = ocon()
      val liste = ListPilotes(alonso(), p)
      liste.supprimer(p).taille shouldBe 1
    }
    it("supprimer should leave the list unchanged when the pilot is not present") {
      val liste = ListPilotes(alonso())
      liste.supprimer(ocon()).taille shouldBe 1
    }
  }
}
