package de.interactive_instruments.xtraplatform.docs

import com.google.gson.Gson
import org.gradle.api.Project
import org.gradle.api.file.FileCollection

class LayerDocsLoader {

    static Docs load(Project project, FileCollection layerJars) {
        Gson gson = new Gson()

        List<LayerDocs> layers = layerJars.files.collect {
            def layerDocs = project.zipTree(it).matching { include LayerDocsTask.LAYER_DOCS_FILE_NAME }.singleFile
            gson.fromJson(layerDocs.text, LayerDocs.class)
        }

        return new Docs(layers)
    }
}
