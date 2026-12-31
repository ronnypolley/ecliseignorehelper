import javax.xml.xpath.*
import javax.xml.parsers.DocumentBuilderFactory

def builder = DocumentBuilderFactory.newInstance().newDocumentBuilder()
def classpath = builder.parse(new File(basedir, ".classpath"))
def external = builder.parse(new File(basedir, "workspace metadata/.classpath"))

assert ignores(classpath, "src/test/java")
assert ignores(classpath, "src/test/javaWithoutAttributes")
assert !ignores(classpath, "src/main/java")
assert ignores(external, "src/test/java")
assert !ignores(external, "src/main/java")

def ignores(document, String path) {
	def xpath = XPathFactory.newInstance().newXPath()
	xpath.evaluate("//classpathentry[@path='$path']/attributes/attribute[@name='ignore_optional_problems']/@value", document) == "true"
}
