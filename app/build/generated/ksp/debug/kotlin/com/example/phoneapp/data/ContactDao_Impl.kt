package com.example.phoneapp.`data`

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class ContactDao_Impl(
  __db: RoomDatabase,
) : ContactDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfContact: EntityInsertAdapter<Contact>

  private val __deleteAdapterOfContact: EntityDeleteOrUpdateAdapter<Contact>

  private val __updateAdapterOfContact: EntityDeleteOrUpdateAdapter<Contact>
  init {
    this.__db = __db
    this.__insertAdapterOfContact = object : EntityInsertAdapter<Contact>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `contacts` (`id`,`name`,`phoneNumber`) VALUES (nullif(?, 0),?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Contact) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.phoneNumber)
      }
    }
    this.__deleteAdapterOfContact = object : EntityDeleteOrUpdateAdapter<Contact>() {
      protected override fun createQuery(): String = "DELETE FROM `contacts` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Contact) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
    this.__updateAdapterOfContact = object : EntityDeleteOrUpdateAdapter<Contact>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `contacts` SET `id` = ?,`name` = ?,`phoneNumber` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Contact) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.phoneNumber)
        statement.bindLong(4, entity.id.toLong())
      }
    }
  }

  public override suspend fun insert(contact: Contact): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfContact.insert(_connection, contact)
  }

  public override suspend fun delete(contact: Contact): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfContact.handle(_connection, contact)
  }

  public override suspend fun update(contact: Contact): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfContact.handle(_connection, contact)
  }

  public override fun getAllContacts(): Flow<List<Contact>> {
    val _sql: String = "SELECT * FROM contacts ORDER BY name ASC"
    return createFlow(__db, false, arrayOf("contacts")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfPhoneNumber: Int = getColumnIndexOrThrow(_stmt, "phoneNumber")
        val _result: MutableList<Contact> = mutableListOf()
        while (_stmt.step()) {
          val _item: Contact
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpPhoneNumber: String
          _tmpPhoneNumber = _stmt.getText(_columnIndexOfPhoneNumber)
          _item = Contact(_tmpId,_tmpName,_tmpPhoneNumber)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
