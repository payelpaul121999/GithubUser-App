package com.droid.githubuserdetails.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.droid.data.api.Api
import com.droid.data.model.modelGithub.GitHubEvent

class GithubPagingSource(
    private val api: Api
) : PagingSource<Int, GitHubEvent>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, GitHubEvent> {

        val page = params.key ?: 1

        return try {
            val events = api.getEvents(
                perPage = params.loadSize,
                page = page
            )

            LoadResult.Page(
                data = events!!,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (events.isEmpty()) null else page + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, GitHubEvent>
    ): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}