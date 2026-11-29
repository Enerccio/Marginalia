package com.github.enerccio.marginalia.instruct;

import com.github.enerccio.llm.commons.instruct.PublicAPISignatureContract;
import com.github.enerccio.marginalia.architecture.ModuleClasses;

import java.nio.file.Path;
import java.util.List;

/**
 * The {@code @PublicAPI} declarations of Marginalia's own {@code @Extendable} classes ({@code from} is Marginalia's
 * version); the library checks its classes in its own build.
 */
class PublicAPISignatureTest extends PublicAPISignatureContract {

    @Override
    protected List<Path> classRoots() {
        return List.of(ModuleClasses.roots().get(ModuleClasses.APP));
    }

    @Override
    protected int minimumExtendableClasses() {
        return 80;
    }
}
