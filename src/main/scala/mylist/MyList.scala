package mylist

import scala.util.Random

sealed trait MyList[+A] // `List` data type, parameterized on a type, `A`
case object Nil extends MyList[Nothing] // A `List` data constructor representing the empty list
/* Another data constructor, representing nonempty lists. Note that `tail` is another `List[A]`,
which may be `Nil` or another `Cons`.
 */
case class Cons[+A](head: A, tail: MyList[A]) extends MyList[A]

object MyList { // `List` companion object. Contains functions for creating and working with lists.

  def sum(ints: MyList[Int]): Int = ints match { // A function that uses pattern matching to add up a list of integers
    case Nil => 0 // The sum of the empty list is 0.
    case Cons(x, xs) =>
      x + sum(
        xs
      ) // The sum of a list starting with `x` is `x` plus the sum of the rest of the list.
  }

  // produit des elements de la liste
  def product(ds: MyList[Double]): Double = ds match {
    case Nil => 1.0
    case Cons(0.0, _) => 0.0
    case Cons(x, xs) => x * product(xs)
  }

  def apply[A](as: A*): MyList[A] = // Variadic function syntax
    if (as.isEmpty) Nil
    else Cons(as.head, apply(as.tail: _*))

  // rajoutez un element a la fin de la liste
  def append[A](a1: MyList[A], a2: MyList[A]): MyList[A] = a1 match {
    case Nil => a2
    case Cons(h, t) => Cons(h, append(t, a2))
  }

  // renvoie la liste sauf le premier element
  def tail[A](l: MyList[A]): MyList[A] = l match {
    case Nil => throw new NoSuchElementException("tail of empty list")
    case Cons(_, t) => t
  }

  // renvoie le premier element
  def head[A](l: MyList[A]): A = l match {
    case Nil => throw new NoSuchElementException("head of empty list")
    case Cons(h, _) => h
  }

  // modifier le premier element
  def setHead[A](l: MyList[A], h: A): MyList[A] = l match {
    case Nil => throw new NoSuchElementException("setHead of empty list")
    case Cons(_, t) => Cons(h, t)
  }

  // supprimer l'element avec l'indice n (supprime les n premiers elements)
  def drop[A](l: MyList[A], n: Int): MyList[A] =
    if (n <= 0) l
    else l match {
      case Nil => Nil
      case Cons(_, t) => drop(t, n - 1)
    }

  // supprimer tant que la fonction f (condition) est respecté
  def dropWhile[A](l: MyList[A], f: A => Boolean): MyList[A] = l match {
    case Cons(h, t) if f(h) => dropWhile(t, f)
    case _ => l
  }

  // filtrer la liste sur la fonction f (condition)
  // hint utilisez la fonction dropWhile ;)
  def filter[A](l: MyList[A], f: A => Boolean): MyList[A] = {
    def loop(remaining: MyList[A], acc: MyList[A]): MyList[A] =
      dropWhile(remaining, (a: A) => !f(a)) match {
        case Nil => reverse(acc)
        case Cons(h, t) => loop(t, Cons(h, acc))
      }
    loop(l, Nil)
  }

  // renvoie tout sauf le dernier element
  def init[A](l: MyList[A]): MyList[A] = l match {
    case Nil => throw new NoSuchElementException("init of empty list")
    case Cons(_, Nil) => Nil
    case Cons(h, t) => Cons(h, init(t))
  }

  // la taille de la liste
  def length[A](l: MyList[A]): Int = {
    def loop(l: MyList[A], acc: Int): Int = l match {
      case Nil => acc
      case Cons(_, t) => loop(t, acc + 1)
    }
    loop(l, 0)
  }

  // inverser les elements de la liste
  // hint : utilisez une fonction auxiliaire recursive avec un accumulateur
  def reverse[A](l: MyList[A]): MyList[A] = {
    def loop(remaining: MyList[A], acc: MyList[A]): MyList[A] = remaining match {
      case Nil => acc
      case Cons(h, t) => loop(t, Cons(h, acc))
    }
    loop(l, Nil)
  }

  // recuperer l'element avec l'indice n
  def get[A](n: Int, ls: MyList[A]): A = {
    if (n < 0) throw new IndexOutOfBoundsException(s"index $n < 0")
    def loop(l: MyList[A], i: Int): A = l match {
      case Nil => throw new IndexOutOfBoundsException(s"index $n out of bounds")
      case Cons(h, t) => if (i == 0) h else loop(t, i - 1)
    }
    loop(ls, n)
  }

  // recuperer n'importe quel element de la liste
  def getRandom[A](l: MyList[A]): A = {
    val n = length(l)
    if (n == 0) throw new NoSuchElementException("getRandom on empty list")
    get(Random.nextInt(n), l)
  }

  // utilitaire : convertit une MyList en List (Scala standard), utile pour les autres packages
  def toScalaList[A](l: MyList[A]): List[A] = {
    def loop(l: MyList[A], acc: List[A]): List[A] = l match {
      case Nil => acc.reverse
      case Cons(h, t) => loop(t, h :: acc)
    }
    loop(l, List.empty[A])
  }

  // utilitaire : convertit une List (Scala standard) en MyList
  def fromScalaList[A](l: List[A]): MyList[A] =
    l.foldRight(Nil: MyList[A])((a, acc) => Cons(a, acc))

  // foldLeft utilitaire generique, pratique pour les autres packages (sum, count etc.)
  def foldLeft[A, B](l: MyList[A], z: B)(f: (B, A) => B): B = {
    def loop(l: MyList[A], acc: B): B = l match {
      case Nil => acc
      case Cons(h, t) => loop(t, f(acc, h))
    }
    loop(l, z)
  }

  // map utilitaire generique
  def map[A, B](l: MyList[A])(f: A => B): MyList[B] = l match {
    case Nil => Nil
    case Cons(h, t) => Cons(f(h), map(t)(f))
  }
}
