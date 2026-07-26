package mylist

import org.scalatest.funspec.AnyFunSpec
import org.scalatest.matchers.should.Matchers

class MyListTest extends AnyFunSpec with Matchers {

  describe("MyList") {

    it("sum should add up a list of integers") {
      MyList.sum(MyList(1, 2, 3)) shouldBe 6
    }
    it("sum of an empty list should be 0") {
      MyList.sum(Nil) shouldBe 0
    }

    it("product should multiply the elements of a list") {
      MyList.product(MyList(1.0, 2.0, 4.0)) shouldBe 8.0
    }
    it("product with a 0.0 element should short-circuit to 0.0") {
      MyList.product(MyList(3.0, 0.0, 5.0)) shouldBe 0.0
    }

    it("append should concatenate two non-empty lists") {
      MyList.toScalaList(MyList.append(MyList(1, 2), MyList(3, 4))) shouldBe List(1, 2, 3, 4)
    }
    it("append with an empty first list should return the second list") {
      MyList.toScalaList(MyList.append(Nil, MyList(1, 2))) shouldBe List(1, 2)
    }

    it("tail should return every element except the first") {
      MyList.toScalaList(MyList.tail(MyList(1, 2, 3))) shouldBe List(2, 3)
    }
    it("tail on an empty list should throw") {
      an[NoSuchElementException] should be thrownBy MyList.tail(Nil)
    }

    it("head should return the first element") {
      MyList.head(MyList(1, 2, 3)) shouldBe 1
    }
    it("head on an empty list should throw") {
      an[NoSuchElementException] should be thrownBy MyList.head(Nil)
    }

    it("setHead should replace the first element") {
      MyList.toScalaList(MyList.setHead(MyList(1, 2, 3), 9)) shouldBe List(9, 2, 3)
    }
    it("setHead on an empty list should throw") {
      an[NoSuchElementException] should be thrownBy MyList.setHead(Nil, 1)
    }

    it("drop should remove the first n elements") {
      MyList.toScalaList(MyList.drop(MyList(1, 2, 3, 4), 2)) shouldBe List(3, 4)
    }
    it("drop with n=0 should return the list unchanged") {
      MyList.toScalaList(MyList.drop(MyList(1, 2, 3), 0)) shouldBe List(1, 2, 3)
    }

    it("dropWhile should remove elements while the predicate holds") {
      MyList.toScalaList(MyList.dropWhile(MyList(1, 2, 3, 4), (x: Int) => x < 3)) shouldBe List(3, 4)
    }
    it("dropWhile with an always-false predicate should return the list unchanged") {
      MyList.toScalaList(MyList.dropWhile(MyList(1, 2, 3), (x: Int) => false)) shouldBe List(1, 2, 3)
    }

    it("filter should keep only elements matching the predicate") {
      MyList.toScalaList(MyList.filter(MyList(1, 2, 3, 4, 5), (x: Int) => x % 2 == 0)) shouldBe List(2, 4)
    }
    it("filter with no matches should return an empty list") {
      MyList.toScalaList(MyList.filter(MyList(1, 3, 5), (x: Int) => x % 2 == 0)) shouldBe List()
    }

    it("init should return every element except the last") {
      MyList.toScalaList(MyList.init(MyList(1, 2, 3))) shouldBe List(1, 2)
    }
    it("init on an empty list should throw") {
      an[NoSuchElementException] should be thrownBy MyList.init(Nil)
    }

    it("length should count the elements of a list") {
      MyList.length(MyList(1, 2, 3, 4)) shouldBe 4
    }
    it("length of an empty list should be 0") {
      MyList.length(Nil) shouldBe 0
    }

    it("reverse should invert the order of elements") {
      MyList.toScalaList(MyList.reverse(MyList(1, 2, 3))) shouldBe List(3, 2, 1)
    }
    it("reverse of an empty list should be the empty list") {
      MyList.reverse(Nil) shouldBe Nil
    }

    it("get should return the element at the given index") {
      MyList.get(2, MyList(10, 20, 30)) shouldBe 30
    }
    it("get with an out-of-bounds index should throw") {
      an[IndexOutOfBoundsException] should be thrownBy MyList.get(5, MyList(1, 2, 3))
    }

    it("getRandom should return an element that belongs to the list") {
      val list = MyList(1, 2, 3)
      List(1, 2, 3) should contain(MyList.getRandom(list))
    }
    it("getRandom on an empty list should throw") {
      an[NoSuchElementException] should be thrownBy MyList.getRandom(Nil)
    }
  }
}
