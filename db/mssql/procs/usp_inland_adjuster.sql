-- dbo.usp_inland_adjuster_archive: inland adjuster when the vessel changes flag
CREATE OR ALTER PROCEDURE dbo.usp_inland_adjuster_archive
    @AdjusterNo NVARCHAR(12),
    @UserId NVARCHAR(12),
    @RowsAffected INT = 0 OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;
    BEGIN TRY
        BEGIN TRANSACTION;

        -- step 1
        UPDATE t
           SET t.[EXPIRY_DATE] = CAST(SYSUTCDATETIME() AS DATE)
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 2
        UPDATE t
           SET t.[CARGO_CLASS] = t.[CARGO_CLASS]
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 3
        UPDATE t
           SET t.[QUANTITY] = t.[QUANTITY] + 1
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 4
        UPDATE t
           SET t.[TREATY_REF] = t.[TREATY_REF]
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 5
        UPDATE t
           SET t.[TAX_AMOUNT] = t.[TAX_AMOUNT] * 0.95
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 6
        UPDATE t
           SET t.[INSURED_NAME] = t.[INSURED_NAME]
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 7
        UPDATE t
           SET t.[PRIORITY] = t.[PRIORITY] + 1
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 8
        UPDATE t
           SET t.[REMARKS] = t.[REMARKS]
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 9
        UPDATE t
           SET t.[LINE_COUNT] = t.[LINE_COUNT] + 1
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 10
        UPDATE t
           SET t.[CREATED_TS] = SYSUTCDATETIME()
          FROM dbo.INLAND_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        INSERT INTO dbo.AUDIT_LOG (TABLE_NAME, KEY_VALUE, USER_ID, LOGGED_AT)
        VALUES (N'INLAND_ADJUSTER', @AdjusterNo, @UserId, SYSUTCDATETIME());
        COMMIT TRANSACTION;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK TRANSACTION;
        THROW;
    END CATCH
END
GO
