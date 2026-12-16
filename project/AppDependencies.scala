import sbt.*

object AppDependencies {

  val bootStrapVersion = "10.10.0"
  val playVersion      = "play-30"

  val compile = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc" %% s"play-frontend-hmrc-$playVersion"            % "13.19.0",
    "uk.gov.hmrc" %% s"play-conditional-form-mapping-$playVersion" % "3.5.0",
    "uk.gov.hmrc" %% s"bootstrap-frontend-$playVersion"            % bootStrapVersion
  )

  val test = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-test-$playVersion" % bootStrapVersion,
    "org.scalatestplus" %% "scalacheck-1-15"              % "3.2.11.0",
    "org.scalatestplus" %% "mockito-3-4"                  % "3.2.10.0",
    "org.jsoup"          % "jsoup"                        % "1.17.2",
    "org.scalatestplus" %% "mockito-4-11"                 % "3.2.17.0",
    "org.scalacheck"    %% "scalacheck"                   % "1.18.0"
  ).map(_ % "test")

  def apply(): Seq[ModuleID] = compile ++ test
}
