package com.apska

import com.apska.model.Test
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing


fun Application.configureRouting() {
    routing {
        get("/") {
            //call.respondText("Hello World!")
            call.respond(Test("Hello Test World!"))
        }
    }
}