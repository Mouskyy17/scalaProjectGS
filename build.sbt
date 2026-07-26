name := "scalaProjectGS"

version := "0.1"

scalaVersion := "2.13.12"

libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.12" % "test"

// Etape 05 : set the main class for the main 'sbt run' task
mainClass in (Compile, run) := Some("mainPackage.Main")

// permet de lancer le run automatiquement lors du packaging (sbt-assembly / stage)
Compile / mainClass := Some("mainPackage.Main")
