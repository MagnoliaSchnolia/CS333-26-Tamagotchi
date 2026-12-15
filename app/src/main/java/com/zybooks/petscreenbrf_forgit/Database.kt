package com.zybooks.petscreenbrf_forgit


import android.R
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.annotation.Nullable
import androidx.core.content.res.TypedArrayUtils.getResourceId

/*fun LoadPetItems() : List<PetModel> {
    return listOf(
        PetModel(0, "Wormholder", R.drawable.placeholder_pet, true, false, true, PetStates.MOVING),
        PetModel(1, "Purpleholder", R.drawable.purpleplaceholder_pet, false, false, true, PetStates.IDLE)

    )
}*/

class Database(private val context: Context) :
    SQLiteOpenHelper(
        context,
        "Tamachopp.db",
        null,
        1
    ) {

    override fun onCreate(db: SQLiteDatabase) {

        initLumberTable(db)
        initPetTable(db)
        initPlayerTable(db)
        //Brody should create his init functions
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS lumber_upgrades")
        db.execSQL("DROP TABLE IF EXISTS pet_table")
        db.execSQL("DROP TABLE IF EXISTS player_resources")
        //Brody should drop his tables in here
        onCreate(db)
    }

    private fun initLumberTable(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS lumber_upgrades (
                upgrade_id INTEGER PRIMARY KEY,
                string_tag_name TEXT NOT NULL,
                image_name TEXT NOT NULL,
                upgrade_text TEXT NOT NULL,
                effect_amount INTEGER NOT NULL DEFAULT 0,
                cost INTEGER NOT NULL DEFAULT 0,
                is_selected INTEGER NOT NULL DEFAULT 0
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT INTO lumber_upgrades
            (
                upgrade_id,
                string_tag_name,
                image_name,
                upgrade_text,
                effect_amount,
                cost,
                is_selected
            )
            VALUES
                (1, 'wood_cutting_upgrade_1', 'axe', '+1 Wood', 1, 10, 1),
                (2, 'wood_cutting_upgrade_2', 'axe', '+2 Wood', 2, 20, 0),
                (3, 'wood_cutting_upgrade_3', 'axe', '+3 Wood', 3, 30, 0),
                (4, 'wood_cutting_upgrade_4', 'axe', '+4 Wood', 4, 40, 0),
                (5, 'wood_cutting_upgrade_5', 'axe', '+5 Wood', 5, 50, 0),
                (6, 'wood_cutting_upgrade_6', 'axe', '+6 Wood', 6, 60, 0),
                (7, 'wood_cutting_upgrade_7', 'axe', '+7 Wood', 7, 70, 0),
                (8, 'wood_cutting_upgrade_8', 'axe', '+8 Wood', 8, 80, 0),
                (9, 'wood_cutting_upgrade_9', 'axe', '+9 Wood', 9, 90, 0),
                (10, 'wood_cutting_upgrade_10', 'axe', '+10 Wood', 10, 100, 0);
            """.trimIndent()
        )
    }

    fun getAllLumberUpgrades(): List<LumberModelClass> {

        val upgrades = mutableListOf<LumberModelClass>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT *
            FROM lumber_upgrades
            ORDER BY upgrade_id
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            val upgradeId = cursor.getInt(cursor.getColumnIndexOrThrow("upgrade_id"))
            val stringTagName = cursor.getString(cursor.getColumnIndexOrThrow("string_tag_name"))

            @Suppress("DiscouragedApi")
            val stringResourceId = context.resources.getIdentifier(
                stringTagName,
                "string",
                context.packageName
            )

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("image_name"))

            @Suppress("DiscouragedApi")
            val imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )

            val upgradeText = cursor.getString(cursor.getColumnIndexOrThrow("upgrade_text"))
            val effectAmount = cursor.getInt(cursor.getColumnIndexOrThrow("effect_amount"))
            val cost = cursor.getInt(cursor.getColumnIndexOrThrow("cost"))
            val isSelected = cursor.getInt(cursor.getColumnIndexOrThrow("is_selected"))

            upgrades.add(
                LumberModelClass(
                    upgradeId, stringResourceId, imageResourceId, upgradeText,
                    effectAmount, cost, isSelected == 1
                )

                //  cursor.getInt(cursor.getColumnIndexOrThrow(upgrade_id))
            )
        }

        cursor.close()

        return upgrades
    }

    //Brody should create a method per table
    private fun initPetTable(db: SQLiteDatabase) {
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS pet_table (
                    typeOfPet INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    petImageName TEXT NOT NULL,
                    isSelected INTEGER NOT NULL,
                    isWorking INTEGER NOT NULL DEFAULT 0,
                    isOwned INTEGER NOT NULL DEFAULT 1,
                    petState INTEGER NOT NULL DEFAULT 0,
                    petLove FLOAT NOT NULL DEFAULT 100,
                    petEnergy FLOAT NOT NULL DEFAULT 100,
                    petHunger FLOAT NOT NULL DEFAULT 100,
                    petThirst FLOAT NOT NULL DEFAULT 100
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT INTO pet_table
            (
                typeOfPet,
                name,
                petImageName,
                isSelected,
                isWorking,
                isOwned,
                petState,
                petLove,
                petEnergy,
                petHunger,
                petThirst
            )
            VALUES
                (0, 'wormholder', 'placeholder_pet', 1, 0, 1, 1, 75, 75, 75, 75),
                (1, 'purpleholder', 'purpleplaceholder_pet', 0, 0, 1, 0, 100, 100, 100, 100),
                (2, 'greenholder', 'greenplaceholder_pet', 0, 0, 0, 0, 100, 100, 100, 100),
                (3, 'pbnjellyfish', "pbjellyfish_pet", 0, 0, 0, 0, 100, 100, 100, 100);
            """.trimIndent()
        )
    }

    fun getAllPets(): List<PetModel> {
        val pets = mutableListOf<PetModel>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT *
            FROM pet_table
            ORDER BY typeOfPet
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            val typeOfPet = cursor.getInt(cursor.getColumnIndexOrThrow("typeOfPet"))
            val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))

            @Suppress("DiscouragedApi")
            val StringResourceId = context.resources.getIdentifier(
                name,
                "string",
                context.packageName
            )

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("petImageName"))

            @Suppress("DiscouragedApi")
            val imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )

            val isSelected = cursor.getInt(cursor.getColumnIndexOrThrow("isSelected"))
            val isSelectedBool: Boolean = (isSelected == 1)
            val isWorking = cursor.getInt(cursor.getColumnIndexOrThrow("isWorking"))
            val isWorkingBool: Boolean = (isWorking == 1)
            val isOwned = cursor.getInt(cursor.getColumnIndexOrThrow("isOwned"))
            val isOwnedBool: Boolean = (isOwned == 1)
            val petState = cursor.getInt(cursor.getColumnIndexOrThrow("petState"))
            val petLove = cursor.getFloat(cursor.getColumnIndexOrThrow("petLove"))
            val petEnergy = cursor.getFloat(cursor.getColumnIndexOrThrow("petEnergy"))
            val petHunger = cursor.getFloat(cursor.getColumnIndexOrThrow("petHunger"))
            val petThirst = cursor.getFloat(cursor.getColumnIndexOrThrow("petThirst"))


            pets.add(
                PetModel(
                    typeOfPet,
                    StringResourceId,
                    imageResourceId,
                    isSelectedBool,
                    isWorkingBool,
                    isOwnedBool,
                    PetStates.fromId(petState),
                    petLove,
                    petEnergy,
                    petHunger,
                    petThirst
                )

                //  cursor.getInt(cursor.getColumnIndexOrThrow(upgrade_id))
            )
        }

        cursor.close()

        return pets
    }

    fun getOwnedPets(): List<PetModel> {
        val pets = mutableListOf<PetModel>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT *
            FROM pet_table
            WHERE isOwned = 1
            ORDER BY typeOfPet
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            val typeOfPet = cursor.getInt(cursor.getColumnIndexOrThrow("typeOfPet"))
            val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))

            @Suppress("DiscouragedApi")
            val StringResourceId = context.resources.getIdentifier(
                name,
                "string",
                context.packageName
            )

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("petImageName"))

            @Suppress("DiscouragedApi")
            val imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )

            val isSelected = cursor.getInt(cursor.getColumnIndexOrThrow("isSelected"))
            val isSelectedBool: Boolean = (isSelected == 1)
            val isWorking = cursor.getInt(cursor.getColumnIndexOrThrow("isWorking"))
            val isWorkingBool: Boolean = (isWorking == 1)
            val isOwned = cursor.getInt(cursor.getColumnIndexOrThrow("isOwned"))
            val isOwnedBool: Boolean = (isOwned == 1)
            val petState = cursor.getInt(cursor.getColumnIndexOrThrow("petState"))
            val petLove = cursor.getFloat(cursor.getColumnIndexOrThrow("petLove"))
            val petEnergy = cursor.getFloat(cursor.getColumnIndexOrThrow("petEnergy"))
            val petHunger = cursor.getFloat(cursor.getColumnIndexOrThrow("petHunger"))
            val petThirst = cursor.getFloat(cursor.getColumnIndexOrThrow("petThirst"))


            pets.add(
                PetModel(
                    typeOfPet,
                    StringResourceId,
                    imageResourceId,
                    isSelectedBool,
                    isWorkingBool,
                    isOwnedBool,
                    PetStates.fromId(petState),
                    petLove,
                    petEnergy,
                    petHunger,
                    petThirst
                )

                //  cursor.getInt(cursor.getColumnIndexOrThrow(upgrade_id))
            )
        }

        cursor.close()

        return pets
    }

    private fun initPlayerTable(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS player_resources (
                resource_type STRING PRIMARY KEY,
                resource_amount INTEGER NOT NULL
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT INTO player_resources
            (
                resource_type,
                resource_amount
            )
            VALUES
                ('Wood', 100),
                ("Water", 100),
                ("Food", 100);
            """.trimIndent()
        )
    }

    fun getAllPlayerResources(): MutableMap<String, Int> {//mutableMapOf<String, Int> {

        val resources = mutableMapOf<String, Int>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT *
            FROM player_resources
            ORDER BY resource_type
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            val resource_amount = cursor.getInt(cursor.getColumnIndexOrThrow("upgrade_text"))
            val resource_name = cursor.getString(cursor.getColumnIndexOrThrow("effect_amount"))

            resources.put(resource_name, resource_amount)


                //  cursor.getInt(cursor.getColumnIndexOrThrow(upgrade_id))

        }

        cursor.close()

        return resources
    }

    private fun initShopTable(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS shop_table (
                content_id INTEGER PRIMARY KEY,
                title TEXT NOT NULL,
                description TEXT NOT NULL,
                image_name TEXT NOT NULL,
                hover_text TEXT NOT NULL,
                cost INTEGER NOT NULL DEFAULT 0,
                is_selected INTEGER NOT NULL DEFAULT 0
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT INTO shop_table
            (
                content_id,
                title,
                description,
                image_name,
                hover_text,
                cost,
                is_selected
            )
            VALUES
                (1, 'water', 'A bottle of water.', 'water', 'Purchase water', 5, 1),
                (2, 'food', 'A can of food.', 'food', 'Purchase food', 5, 0),
                (3, 'pet_egg_01', 'A strange looking egg.', 'egg', 'Purchase egg', 50, 0),
                (4, 'pet_egg_02', 'A pink looking egg.', 'egg', 'Purchase egg', 50, 0),
                (5, 'pet_egg_03', 'A furious looking egg.', 'egg', 'Purchase egg', 50, 0),
                (6, 'pet_egg_04', 'A normal looking egg.', 'egg', 'Purchase egg', 50, 0),
                (7, 'pet_egg_05', 'A suspicious looking egg.', 'egg', 'Purchase egg', 50, 0),
                (8, 'pet_egg_06', 'A eggious egging egg.', 'egg', 'Purchase egg', 50, 0),
                (9, 'pet_egg_07', 'A fast looking egg.', 'egg', 'Purchase egg', 50, 0),
                (10, 'pet_egg_08', 'An egg.', 'egg', 'Purchase egg', 100, 0);
            """.trimIndent()
        )
    }
    fun getAllShopUpgrades(): List<ShopModelClass> {

        val shopItems = mutableListOf<ShopModelClass>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            """
            SELECT *
            FROM shop_table
            ORDER BY content_id
            """.trimIndent(),
            null
        )

        while (cursor.moveToNext()) {

            val contentId = cursor.getInt(cursor.getColumnIndexOrThrow("content_id"))
            val titleTag = cursor.getString(cursor.getColumnIndexOrThrow("title"))
            @Suppress("DiscouragedApi")
            val title = context.resources.getIdentifier(
                titleTag,
                "string",
                context.packageName
            )
            val descriptionTag = cursor.getString(cursor.getColumnIndexOrThrow("description"))
            @Suppress("DiscouragedApi")
            val description = context.resources.getIdentifier(
                descriptionTag,
                "string",
                context.packageName
            )
            val imageName = cursor.getString(cursor.getColumnIndexOrThrow("image_name"))
            @Suppress("DiscouragedApi")
            val imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )
            val hoverText = cursor.getString(cursor.getColumnIndexOrThrow("hover_text"))
            val cost = cursor.getInt(cursor.getColumnIndexOrThrow("cost"))
            val isSelected = cursor.getInt(cursor.getColumnIndexOrThrow("is_selected"))

            shopItems.add(
                ShopModelClass(
                    contentId, title, description, imageResourceId ,hoverText, cost, isSelected == 1
                )
            )
        }

        cursor.close()

        return shopItems
    }
}