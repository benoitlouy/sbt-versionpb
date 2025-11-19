import sbt._

lazy val scala212 = "2.12.18"
ThisBuild / organization := "com.github.benoitlouy"
ThisBuild / crossScalaVersions := Seq(scala212)
ThisBuild / scalaVersion := scala212

lazy val `sbt-versionpb` = project
  .enablePlugins(SbtPlugin)
  .settings(
    sbtVersion := "1.9.6",
    scriptedLaunchOpts := {
      scriptedLaunchOpts.value ++
      Seq("-Xmx1024M", "-Dplugin.version=" + version.value)
    },
    scriptedBufferLog := true,
    publishMavenStyle := true
  )

lazy val root = project
  .in(file("."))
  .settings(
publishArtifact := false
    )
  .aggregate(
    `sbt-versionpb`
  )


