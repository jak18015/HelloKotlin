import java.util.*
import java.util.Locale
import java.util.Locale.getDefault

enum class EntityType {
    EASY, MEDIUM, HARD;


    fun getFormattedName() =
        name.lowercase().replaceFirstChar { it.titlecase() }
}

object EntityFactory {
    fun create(type:EntityType): Entity {
        val id = UUID.randomUUID().toString()
        val name = when(type){
            EntityType.EASY -> type.name
            EntityType.MEDIUM -> "Medium"
            EntityType.HARD -> "Hard"
        }
        return Entity(id, name)
    }
}

class Entity(val id: String, val name: String) {
    override fun toString(): String {
        return "id:$id name:$name"
    }
}


fun main() {
    val entity = EntityFactory.create(EntityType.EASY)
    println(entity)

    val mediumEntity = EntityFactory.create(EntityType.MEDIUM)
    println(mediumEntity)

    val hardEntity = EntityFactory.create(EntityType.HARD)
    println(hardEntity)
}