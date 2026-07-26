package pilote

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers
import cars.VoitureSport
import exceptions.{InvalideAgeException, RankRaceException}

class PiloteTest extends AnyFunSpec with Matchers {

  def nouvelleVoiture() = new VoitureSport(320, "911", 3.4, "6 cylindres", 150000, marque = "Porsche")

  describe("Pilote") {

    it("should be created without error when age > 18") {
      noException should be thrownBy new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
    }
    it("should throw InvalideAgeException when age <= 18") {
      an[InvalideAgeException] should be thrownBy new Pilote("Jeune", "Nino", 17, nouvelleVoiture(), experience = 0)
    }

    it("ajouterResultat should accept a classement between 1 and 12") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      noException should be thrownBy p.ajouterResultat("GP Test", 1, 1000)
    }
    it("ajouterResultat should throw RankRaceException for a classement outside [1,12]") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      a[RankRaceException] should be thrownBy p.ajouterResultat("GP Test", 13, 1000)
    }

    it("dejaChampion should be true after a first-place result") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP Test", 1, 1000)
      p.dejaChampion shouldBe true
    }
    it("dejaChampion should be false when the pilot never finished first") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP Test", 2, 500)
      p.dejaChampion shouldBe false
    }

    it("nombreVictoire should count the number of first-place finishes") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 1, 1000)
      p.ajouterResultat("GP2", 1, 1200)
      p.ajouterResultat("GP3", 3, 200)
      p.nombreVictoire shouldBe 2
    }
    it("nombreVictoire should be 0 when there are no wins") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 4, 0)
      p.nombreVictoire shouldBe 0
    }

    it("nombreFoisEnPodium should count results with classement <= 3") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 1, 1000)
      p.ajouterResultat("GP2", 3, 200)
      p.ajouterResultat("GP3", 8, 0)
      p.nombreFoisEnPodium shouldBe 2
    }
    it("nombreFoisEnPodium should be 0 when the pilot never reached the podium") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 10, 0)
      p.nombreFoisEnPodium shouldBe 0
    }

    it("totalDesGain should sum the gains across every course") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 1, 1000)
      p.ajouterResultat("GP2", 2, 500)
      p.totalDesGain shouldBe 1500.0
    }
    it("totalDesGain should be 0 when the pilot has no results") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.totalDesGain shouldBe 0.0
    }

    it("informationPalmares should mention the pilot's name") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.informationPalmares should include("Alonso")
    }
    it("informationPalmares should mention the number of wins") {
      val p = new Pilote("Alonso", "Fernando", 44, nouvelleVoiture(), experience = 20)
      p.ajouterResultat("GP1", 1, 1000)
      p.informationPalmares should include("1 victoire")
    }
  }
}
