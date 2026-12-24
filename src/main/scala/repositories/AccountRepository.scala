package repositories

import example.domain.{AccountId, ClientId, Subject}

/** Placeholder for the account aggregate.
  *
  * There is no account model in `domain/models` yet, and `example.Account` is leftover scaffolding (it carries a plain
  * `password` field and `java.util.Date`). Until a real model exists this stays an opaque alias, written in the
  * project's standard form: an upper bound so it can still be used as a `String`, and an `inline def apply` so
  * constructing one costs nothing at run time.
  */
opaque type Account <: String = String

object Account {
  inline def apply(value: String): Account = value
}

/** Reads and writes accounts.
  *
  * Identifiers are the refined domain types rather than bare `String`/`Long`, so a client id cannot be passed where a
  * subject is expected.
  */
trait AccountRepository[F[_]] {

  def createAccount(account: Account): F[Account]

  def getAccountById(id: AccountId): F[Option[Account]]

  def getAccountByUsername(username: String): F[Option[Account]]

  def getAccountBySubjectId(subjectId: Subject): F[Option[Account]]

  def updateAccount(account: Account): F[Account]

  def deleteAccount(id: AccountId): F[Unit]

  def getExternalAccountsByProvider(provider: String): F[List[Account]]

  def getExternalAccountIdsByClientId(clientId: ClientId): F[List[AccountId]]

  def getAccountsByExternalAccountId(externalAccountId: AccountId): F[List[Account]]
}
