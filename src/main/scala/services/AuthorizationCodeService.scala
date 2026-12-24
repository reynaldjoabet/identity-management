package services

import example.domain.AuthorizationCode

/** Storage for OAuth 2.1 authorization codes.
  *
  * The code type is `example.domain.AuthorizationCode`, the project's iron `RefinedType[String, NonBlank]`. This file
  * previously declared its own `opaque type AuthorizationCode = String`, which shadowed the refined type and let an
  * unchecked, possibly blank string reach the store; `getAuthorizationCode` and `removeAuthorizationCode` then took a
  * plain `String` while `storeAuthorizationCode` took the opaque type, so the same value had two types in one trait.
  */
trait AuthorizationCodeService[F[_]] {

  /** Stores an authorization code and returns the stored value. */
  def storeAuthorizationCode(code: AuthorizationCode): F[AuthorizationCode]

  /** Retrieves an authorization code by its code value. */
  def getAuthorizationCode(code: AuthorizationCode): F[Option[AuthorizationCode]]

  /** Removes an authorization code.
    *
    * A code is single-use: redemption must consume it in one statement rather than reading it here and deleting it
    * afterwards, or two callers can redeem the same code.
    */
  def removeAuthorizationCode(code: AuthorizationCode): F[Unit]
}
