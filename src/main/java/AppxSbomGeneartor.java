import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class AppxSbomGeneartor {
    public static void main(String[] args) {

        try {
            XmlMapper xmlMapper = new XmlMapper();
            AppxManifest appxManifest = xmlMapper.readValue(new File("AppxManifest.xml"), AppxManifest.class);
            String csprojContent = generateStandardCsprojContent(appxManifest.getDependencies());
            saveToFile(csprojContent, "example.csproj");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static String generateStandardCsprojContent(List<Dependency> dependencies) {
        // Стандартное содержимое .csproj файла
        StringBuilder csprojContent = new StringBuilder();
        csprojContent.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        csprojContent.append("<Project Sdk=\"Microsoft.NET.Sdk\">\n");

        if (dependencies != null) {
            csprojContent.append("  <ItemGroup>\n");
            csprojContent.append(dependecyStringGenerator(dependencies));
            csprojContent.append("  </ItemGroup>\n");
        }

        csprojContent.append("</Project>");
        return csprojContent.toString();
    }

    private static  String dependecyStringGenerator(List<Dependency> dependencies){
        StringBuilder sb = new StringBuilder();
        for (Dependency dependency : dependencies) {
            sb.append("    <PackageReference Include=")
                    .append("\"" + dependency.getName() + "\"")
                    .append(" Version=")
                    .append("\""+dependency.getMinVersion() + "\"" )
                    .append(" />")
                    .append(" \n");
        }
        return sb.toString();
    }

    private static void saveToFile(String content, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("Файл " + fileName + " успешно создан.");
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }
}
