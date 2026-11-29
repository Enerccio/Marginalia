package com.github.enerccio.marginalia.api;

import com.github.enerccio.llm.commons.api.ApiCall;
import com.github.enerccio.llm.commons.api.ApiDocs;
import com.github.enerccio.llm.commons.api.ApiResponse;
import com.github.enerccio.llm.commons.api.ApiRoute;
import com.github.enerccio.llm.commons.domain.security.model.ApiScope;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.Set;

/**
 * {@code GET /api/v1/folders}: the folders of the user's books ({@link BookApiTargets#folders}), a call of Marginalia's on the
 * platform's API.
 */
public class FoldersApiRoute implements ApiRoute {

    private static final ApiDocs.Route ROUTE = new ApiDocs.Route("GET", "/folders", ApiScope.READ, "Books and commands",
            "The folders of the user",
            "Each with its uuid, name, parent (the uuid of the folder it is in, null at the top level), path and the uuids of the"
                    + " books directly in it (those only in the extended API with all).", false, ApiDocs.Body.NONE, ApiDocs.Answer.ARRAY,
            BookApiTargets.ALL_QUERY, Set.of(BookApiTargets.ALL));

    @Autowired
    @Lazy
    private BookApiTargets targets;

    @Override
    public ApiDocs.Route route() {
        return ROUTE;
    }

    @Override
    public ApiResponse handle(ApiCall call) throws Exception {
        return ApiResponse.json(200, targets.folders(call.request().flag(BookApiTargets.ALL)));
    }
}
