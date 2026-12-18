package com.zybooks.petscreenbrf_forgit


import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.core.content.res.TypedArrayUtils.getResourceId
import androidx.annotation.Nullable

class Database(private val context: Context) :
    SQLiteOpenHelper(
        context,
        "Tamachopp.db",
        null,
        6
    ) {

    override fun onCreate(db: SQLiteDatabase) {

        initLumberTable(db)
        initPetTable(db)
        initShopTable(db)
        initInventoryTable(db) //added to hold lumber being counted in Lumber game

    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS lumber_upgrades")
        db.execSQL("DROP TABLE IF EXISTS pet_table")
        db.execSQL("DROP TABLE IF EXISTS shop_table")
        db.execSQL("DROP TABLE IF EXISTS inventory_table")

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
                is_selected INTEGER NOT NULL DEFAULT 0,
                is_unlocked INTEGER NOT NULL DEFAULT 0
            );
            """.trimIndent()
        )

        db.execSQL(
            """
            INSERT OR REPLACE INTO lumber_upgrades
            (
                upgrade_id,
                string_tag_name,
                image_name,
                upgrade_text,
                effect_amount,
                cost,
                is_selected,
                is_unlocked
            )
            VALUES
                (1, 'wood_cutting_upgrade_1', 'axe', '+1 Wood', 1, 0, 1, 1),
                (2, 'wood_cutting_upgrade_2', 'axe', '+2 Wood', 2, 25, 0, 0),
                (3, 'wood_cutting_upgrade_3', 'axe', '+3 Wood', 5, 75, 0, 0),
                (4, 'wood_cutting_upgrade_4', 'axe', '+4 Wood', 10, 150, 0, 0),
                (5, 'wood_cutting_upgrade_5', 'axe', '+5 Wood', 20, 300, 0, 0),
                (6, 'wood_cutting_upgrade_6', 'axe', '+6 Wood', 40, 600, 0, 0),
                (7, 'wood_cutting_upgrade_7', 'axe', '+7 Wood', 80, 1200, 0, 0),
                (8, 'wood_cutting_upgrade_8', 'axe', '+8 Wood', 150, 2500, 0, 0),
                (9, 'wood_cutting_upgrade_9', 'axe', '+9 Wood', 300, 5000, 0, 0),
                (10, 'wood_cutting_upgrade_10', 'axe', '+10 Wood', 600, 10000, 0, 0);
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
            var stringResourceId = context.resources.getIdentifier(
                stringTagName,
                "string",
                context.packageName
            )
            if (stringResourceId == 0) {
                stringResourceId = R.string.idle_screen_name
            }

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("image_name"))

            @Suppress("DiscouragedApi")
            var imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )
            if (imageResourceId == 0) {
                imageResourceId = R.drawable.food
            }

            val upgradeText = cursor.getString(cursor.getColumnIndexOrThrow("upgrade_text"))
            val effectAmount = cursor.getInt(cursor.getColumnIndexOrThrow("effect_amount"))
            val cost = cursor.getInt(cursor.getColumnIndexOrThrow("cost"))
            val isSelectedAxe = cursor.getInt(cursor.getColumnIndexOrThrow("is_selected"))
            val isUnlocked = cursor.getInt(cursor.getColumnIndexOrThrow("is_unlocked"))

            upgrades.add(
                LumberModelClass(
                    upgradeId, stringResourceId, imageResourceId, upgradeText,
                    effectAmount,
                    cost,
                    isSelectedAxe == 1,
                    isUnlocked == 1
                )

                //  cursor.getInt(cursor.getColumnIndexOrThrow(upgrade_id))
            )
        }

        cursor.close()

        return upgrades
    }

    //updates the database so only one upgrade can be selected at a time
    fun checkAndUnlockAxeUpgrades(){
        val db = writableDatabase
        db.execSQL("UPDATE lumber_upgrades SET is_unlocked = 1 WHERE upgrade_id = 1 OR cost <= ${getLumberCount()}")
        db.execSQL("UPDATE lumber_upgrades SET is_unlocked = 0 WHERE upgrade_id > 1 AND cost > ${getLumberCount()}")

    }

    //changed //pushes the value of what axe is selected to the database
    fun updateSelection(upgradeId: Int, isSelectedAxe: Boolean) {
        val db = writableDatabase
        // Optional: If only one upgrade can be selected at a time, reset all to 0 first:
        db.execSQL("UPDATE lumber_upgrades SET is_selected = 0")

        // Set the chosen upgrade's is_selected value
        val value = if (isSelectedAxe) 1 else 0
        db.execSQL(
            "UPDATE lumber_upgrades SET is_selected = ? WHERE upgrade_id = ?",
            arrayOf(value, upgradeId)
        )
    }

    private fun initInventoryTable(db: SQLiteDatabase) {
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS inventory_table (
                resource_name TEXT PRIMARY KEY,
                amount INTEGER NOT NULL DEFAULT 0
                ); 
            """.trimIndent()
        )
        db.execSQL(
            """
                INSERT OR IGNORE INTO inventory_table(resource_name, amount)
                VALUES ('lumber', 0);
            """.trimIndent()
        )
    }

    //gets current lumber count
    fun getLumberCount(): Int {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT amount FROM inventory_table WHERE resource_name = 'lumber'",
            null
        )
        var lumberCount = 0
        if (cursor.moveToFirst()) {
            lumberCount = cursor.getInt(cursor.getColumnIndexOrThrow("amount"))
        }
        cursor.close()
        return lumberCount
    }

    //adds or updates lumber count
    fun updateLumberCount(newAmount: Int) {
        val db = writableDatabase
        db.execSQL(
            "UPDATE inventory_table SET amount = ? WHERE resource_name = 'lumber'",
            arrayOf(newAmount)
        )
    }

    private fun initPetTable(db: SQLiteDatabase) {
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS pet_table (
                    typeOfPet INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    petImageName TEXT NOT NULL,
                    isSelectedPet INTEGER NOT NULL,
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
                isSelectedPet,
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
                (3, 'pbnjellyfish', 'pbjellyfish_pet', 0, 0, 0, 0, 100, 100, 100, 100);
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
            var stringResourceId = context.resources.getIdentifier(
                name,
                "string",
                context.packageName
            )
            if (stringResourceId == 0) {
                stringResourceId = R.string.idle_screen_name
            }

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("petImageName"))

            @Suppress("DiscouragedApi")
            var imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )
            if (imageResourceId == 0) {
                imageResourceId = R.drawable.placeholder_pet
            }

            val isSelectedPet = cursor.getInt(cursor.getColumnIndexOrThrow("isSelectedPet"))
            val isSelectedBool: Boolean = (isSelectedPet == 1)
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
                    stringResourceId,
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
            var stringResourceId = context.resources.getIdentifier(
                name,
                "string",
                context.packageName
            )
            if (stringResourceId == 0) {
                stringResourceId = R.string.idle_screen_name
            }

            // val stringValue = context.getString(stringResourceId)

            val imageName =
                cursor.getString(cursor.getColumnIndexOrThrow("petImageName"))

            @Suppress("DiscouragedApi")
            var imageResourceId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            )
            if (imageResourceId == 0) {
                imageResourceId = R.drawable.placeholder_pet
            }

            val isSelectedPet = cursor.getInt(cursor.getColumnIndexOrThrow("isSelectedPet"))
            val isSelectedBool: Boolean = (isSelectedPet == 1)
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
                    stringResourceId,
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

    //updates to databse so only one pet is working at a time
    fun updateWorkingPet(workingPetId: Int) {
        val db = writableDatabase
        //reset all pets value isWorking = 0
        db.execSQL("UPDATE pet_table SET isWorking = 0")
        //set chosen pet value isWorking = 1 and value isSelected = 0
        db.execSQL("UPDATE pet_table SET isWorking = 1, isSelectedPet = 0 WHERE typeOfPet = ?",
            arrayOf(workingPetId))
    }

    //updates to databse so only one pet is selected at a time
    fun updateSelectedPet(selectedPetId: Int) {
        val db = writableDatabase
        db.execSQL("UPDATE pet_table SET isSelectedPet = 0")
        db.execSQL("UPDATE pet_table SET isSelectedPet = 1, isWorking = 0 WHERE typeOfPet = ?",
            arrayOf(selectedPetId)
        )
    }

    //updates to the database to deselect a working pet
    fun stopWorkingPet() {
        val db = writableDatabase
        db.execSQL("UPDATE pet_table SET isWorking = 0")
    }

    //Takes in an array of the pet's states and updates the database with the corresponding tags
    fun updatePets(pet: PetModel){
        val db = writableDatabase
        db.execSQL(
            """
        UPDATE pet_table 
        SET petLove = ?, petEnergy = ?, petHunger = ?, petThirst = ?, petState = ?, isOwned = ?, isSelectedPet = ?, isWorking = ?
        WHERE typeOfPet = ?
        """.trimIndent(),
            arrayOf(
                pet.petLove,
                pet.petEnergy,
                pet.petHunger,
                pet.petThirst,
                pet.petState.state,
                pet.isOwned,
                pet.isSelectedPet,
                pet.isWorking,
                pet.typeOfPet
            )
        )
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
            /* sql = */ """
            INSERT OR IGNORE INTO shop_table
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
                (1, 'water', 'A_bottle_of_water.', 'water', 'Purchase water', 5, 1),
                (2, 'food', 'A_can_of_food.', 'food', 'Purchase food', 5, 0),
                (3, 'pet_egg_01', 'A_strange_looking_egg.', 'egg', 'Purchase egg', 50, 0),
                (4, 'pet_egg_02', 'A_pink_looking_egg.', 'egg', 'Purchase water', 50, 0),
                (5, 'pet_egg_03', 'A_ferious_looking_egg.', 'egg', 'Purchase water', 50, 0),
                (6, 'pet_egg_04', 'A_normal_looking_egg.', 'egg', 'Purchase water', 50, 0),
                (7, 'pet_egg_05', 'A_suspicious_looking_egg.', 'egg', 'Purchase water', 50, 0),
                (8, 'pet_egg_06', 'A_eggious_egging_egg.', 'egg', 'Purchase water', 50, 0),
                (9, 'pet_egg_07', 'A_fast_looking_egg.', 'egg', 'Purchase water', 50, 0),
                (10, 'pet_egg_08', 'An_egg.', 'egg', 'Purchase water', 100, 0);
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
            val isSelectedShop = cursor.getInt(cursor.getColumnIndexOrThrow("is_selected"))

            shopItems.add(
                ShopModelClass(
                    contentId,
                    title,
                    description,
                    imageResourceId,
                    hoverText,
                    cost,
                    isSelectedShop == 1
                )
            )
        }

        cursor.close()

        return shopItems
    }

    //resets all majority of the values in the game
    fun resetAllProgress() {
        val db = writableDatabase
        //resets lumber count to 0
        db.execSQL("INSERT OR REPLACE INTO inventory_table (resource_name, amount) VALUES ('lumber', 0)")

        //resets axe upgrades where axe 1 is selected
        db.execSQL("UPDATE lumber_upgrades SET is_selected = 0")
        db.execSQL("UPDATE lumber_upgrades SET is_selected = 1 WHERE upgrade_id = 1")

        //resets pets so the default pet is loaded and no pet is working
        db.execSQL("UPDATE pet_table SET isWorking = 0, isSelectedPet = 0 ")
        db.execSQL("UPDATE pet_table SET isSelectedPet = 1, petLove = 75, petEnergy = 75, petHunger = 75, petThirst = 75, petState = 1 WHERE typeOfPet = 0")
    }


}