package scala.build.preprocessing.directives

import scala.build.directives.*
import scala.build.errors.BuildException
import scala.build.options.{BuildOptions, ScalaOptions}
import scala.cli.commands.SpecificationLevel

@DirectiveGroupName("Toolkit compiler plugins")
@DirectiveExamples("//> using toolkit.compilerPlugins true")
@DirectiveUsage(
  "//> using toolkit.compilerPlugins _true|false_",
  """`//> using toolkit.compilerPlugins` _true|false_
    |
    |When set, Scala CLI inspects any toolkit dependency (the ones brought in by
    |`using toolkit`) for an embedded list of compiler plugin coordinates and
    |automatically registers them as compiler plugins for the current build.
    |The list is recorded by Scala CLI at publish time from `using plugin`
    |directives present in the toolkit's source.
    |""".stripMargin
)
@DirectiveDescription(
  "Enable automatic compiler plugin registration from toolkit metadata (experimental)."
)
@DirectiveLevel(SpecificationLevel.EXPERIMENTAL)
final case class ToolkitCompilerPlugins(
  @DirectiveName("toolkit.compilerPlugins")
  @DirectiveName("toolkitCompilerPlugins")
  toolkitCompilerPlugins: Option[Boolean] = None
) extends HasBuildOptions {
  def buildOptions: Either[BuildException, BuildOptions] =
    Right(BuildOptions(scalaOptions = ScalaOptions(toolkitCompilerPlugins = toolkitCompilerPlugins)))
}

object ToolkitCompilerPlugins {
  val handler: DirectiveHandler[ToolkitCompilerPlugins] = DirectiveHandler.derive
}
