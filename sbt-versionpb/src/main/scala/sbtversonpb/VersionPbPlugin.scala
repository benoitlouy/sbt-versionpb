package sbtversionpb

import sbt._
import sbt.Keys._
import java.awt.datatransfer.StringSelection
import java.awt.Toolkit

object VersionPbPlugin extends AutoPlugin {
  override def requires: Plugins = Plugins.empty

  override def trigger: PluginTrigger = allRequirements

  trait Keys {
    lazy val versionpb = taskKey[Unit]("copy version to system pasteboard")
  }

  object Keys extends Keys

  object autoImport extends Keys

  import autoImport._

  override def projectSettings: Seq[Setting[_]] = Seq(
    versionpb := versionpbImpl(version.value)
  )

  def versionpbImpl(version: String): Unit = {
    System.setProperty("apple.awt.UIElement", "true")
    val selection = new StringSelection(version)
    val cb = Toolkit.getDefaultToolkit().getSystemClipboard()
    cb.setContents(selection, selection)
  }

}
