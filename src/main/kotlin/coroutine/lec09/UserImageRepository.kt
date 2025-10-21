package coroutine.lec09

import kotlinx.coroutines.delay

class UserImageRepository {

    val userImageMap: Map<String, String> = mapOf("profile1" to "image1", "profile2" to "image2")

    suspend fun findImage(profile: String?, cont: Continuation) {

        delay(100L)

        val result = this.userImageMap.get(profile)

        cont.resumeWith(result)

    }

}