package competition

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers

class CircuitTest extends AnyFunSpec with Matchers {

  describe("Circuit") {

    it("should be created without error when difficulte is within [1,10]") {
      noException should be thrownBy Circuit("Monza", "Italie", 5.79, 4)
    }
    it("should throw an IllegalArgumentException when difficulte is outside [1,10]") {
      an[IllegalArgumentException] should be thrownBy Circuit("Monza", "Italie", 5.79, 11)
    }

    it("toString should mention the circuit's name") {
      Circuit("Monza", "Italie", 5.79, 4).toString should include("Monza")
    }
    it("toString should mention the circuit's location") {
      Circuit("Monza", "Italie", 5.79, 4).toString should include("Italie")
    }
  }
}
